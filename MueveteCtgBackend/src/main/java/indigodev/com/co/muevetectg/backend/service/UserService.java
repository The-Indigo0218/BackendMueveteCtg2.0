package indigodev.com.co.muevetectg.backend.service;

import indigodev.com.co.muevetectg.backend.dto.ticket.InfractionDetails;
import indigodev.com.co.muevetectg.backend.dto.user.RewardRedemptionRequest;
import indigodev.com.co.muevetectg.backend.exception.InvalidRedemptionException;
import indigodev.com.co.muevetectg.backend.exception.ResourceNotFoundException;
import indigodev.com.co.muevetectg.backend.model.*;
import indigodev.com.co.muevetectg.backend.model.report.ParkingInfractionReport;
import indigodev.com.co.muevetectg.backend.repository.InMemoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UserService {

    private final InMemoryRepository repository;
    private static final String TICKET_DISCOUNT_REWARD_ID = "REW-003";


    public User addPointsToUser(String userId, int pointsToAdd, String reason) {
        User user = repository.findUserById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + userId));
        if (pointsToAdd > 0) {
            user.setPoints(user.getPoints() + pointsToAdd);
            registerPointTransaction(userId, pointsToAdd, reason);
            return repository.saveUser(user);
        }
        return user;
    }

    public List<User> getAllUsers() { return repository.findAllUsers(); }

    public User getUserById(String userId) {
        return repository.findUserById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + userId));
    }

    public User redeemReward(String userId, RewardRedemptionRequest request) {
        User user = getUserById(userId);
        Reward reward = repository.findRewardById(request.rewardId())
                .orElseThrow(() -> new ResourceNotFoundException("Award no found with id: " + request.rewardId()));
        if (user.getPoints() < reward.getPointsCost()) {
            throw new InvalidRedemptionException("Your points are not enough. has " + user.getPoints() + ", need " + reward.getPointsCost());
        }
        if (reward.getId().equals(TICKET_DISCOUNT_REWARD_ID)) {
            applyTicketDiscount(user, reward, request.relatedTicketId());
        }
        int pointsCost = reward.getPointsCost();
        createNotification(user.getId(), "Reclamaste " + pointsCost + " points in reward " + reward.getPartnerName() );
        user.setPoints(user.getPoints() - pointsCost);
        registerPointTransaction(userId, -pointsCost, "Canje: " + reward.getDescription());
        return repository.saveUser(user);
    }

    private void applyTicketDiscount(User user, Reward reward, String ticketId) {
        if (ticketId == null || ticketId.isBlank()) {
            throw new InvalidRedemptionException("You need pass a 'relatedTicketId'");
        }

        TrafficTicket ticket = repository.findTicketByIdAndUserId(ticketId, user.getId())
                .orElseThrow(() -> new ResourceNotFoundException("No found ticket with id: " + ticketId + " For this user"));

        if (!ticket.getInfractionCode().equals("C1")) {
            throw new InvalidRedemptionException("This Award is possible with infraction 'C1' (Mal parqueo).");
        }

        if (!ticket.getStatus().equals("Pendiente")) {
            throw new InvalidRedemptionException("Esta recompensa solo se puede aplicar a tiquetes con estado 'Pendiente'.");
        }

        double originalAmount = ticket.getFineAmount();
        double newAmount = originalAmount * 0.5;

        ticket.setFineAmount(newAmount);
        ticket.setStatus("Pagado (50% Puntos)");

        //System.out.println("[AUDIT] Recompensa " + reward.getId() + " aplicada. Tiquete " + ticket.getId() + " actualizado. Nuevo monto: " + newAmount);

    }


    public List<TrafficTicket> getAllTrafficTicketsByUserId(String userId) {
        User user = getUserById(userId);
        return repository.findTicketsByUserId(user.getId());
    }

    public TrafficTicket createTrafficTicket(String userId, String parkingReportId, String plate, String category, String agentId, String description) {
        User user = repository.findUserById(userId).orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + userId));
        InfractionDetails details = repository.getInfractionDetailsById(category).orElseThrow(() -> new ResourceNotFoundException("Infraction not found with Category: " + category));
        TrafficTicket trafficTicket =  TrafficTicket.builder()
                .id(UUID.randomUUID().toString())
                .infractionCode(category)
                .date(LocalDateTime.now())
                .description(details.description())
                .fineAmount(details.fixedFineAmount())
                .status("Pendiente")
                .category(details.category())
                .assignedByAgentId(agentId)
                .agentInfractionDescription(description)
                .userId(userId)
                .plate(plate)
                .build();
        user.getTickets().add(trafficTicket);
        repository.saveUser(user);
        distributeReportReward(parkingReportId);
        return repository.saveTrafficTicket(trafficTicket);
    }

    public void distributeReportReward(String parkingReportId){
        ParkingInfractionReport infractionReport = repository.findParkingReportById(parkingReportId).orElseThrow(() -> new ResourceNotFoundException("ParkingReport not found with id: " + parkingReportId));
        Set<String> usersId = infractionReport.getEvidenceLog().stream()
                .map(Evidence::getSubmitByUserId)
                .collect(Collectors.toSet());

        addPointsToUser(infractionReport.getCreatorUserId(), 20, "Recompensa por reporte Creado");
        createNotification(infractionReport.getCreatorUserId(), "Recompensa por reporte Creado");

        List<User> verifiers = usersId.stream()
                .map(id -> addPointsToUser(id, 5, "Verification report"))
                .toList();

        verifiers.forEach(verifier -> {createNotification(verifier.getId(), "Recompensa por reporte verificar un reporte");});
    }

    public User findUserByPlate(String plate) {
         return repository.findUserByPlate(plate).orElseThrow(() -> new ResourceNotFoundException("User not found with plate: " + plate));
    }

    private void registerPointTransaction(String userId, int points, String reason) {
        PointTransaction transaction = PointTransaction.builder()
                .userId(userId)
                .pointsAmount(points)
                .reason(reason)
                .timestamp(LocalDateTime.now())
                .build();
        repository.savePointTransaction(transaction);
    }

    public List<PointTransaction> getPointHistory(String userId) {
        getUserById(userId);
        return repository.findTransactionsByUserId(userId);
    }

    public Notification createNotification(String userId, String message) {
        Notification notification = Notification.builder()
                .userId(userId)
                .message(message)
                .build();
        return repository.saveNotification(notification);
    }

    public List<Notification> getNotifications(String userId) {
        User user = getUserById(userId);
        return repository.findNotificationsByUserId(user.getId());
    }

}

