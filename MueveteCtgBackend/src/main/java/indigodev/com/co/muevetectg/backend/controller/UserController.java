package indigodev.com.co.muevetectg.backend.controller;

import indigodev.com.co.muevetectg.backend.dto.ticket.CreateTicketDTO;
import indigodev.com.co.muevetectg.backend.dto.user.PointsClaimDTO;
import indigodev.com.co.muevetectg.backend.dto.user.RewardRedemptionRequest;
import indigodev.com.co.muevetectg.backend.model.Notification;
import indigodev.com.co.muevetectg.backend.model.PointTransaction;
import indigodev.com.co.muevetectg.backend.model.TrafficTicket;
import indigodev.com.co.muevetectg.backend.model.User;
import indigodev.com.co.muevetectg.backend.service.UserService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = {"http://localhost:3000", "http://localhost:5173"})
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/{id}/claim-points")
    public User claimPoints(@PathVariable String id, @RequestBody PointsClaimDTO pointsClaim) {
        return userService.addPointsToUser(id, pointsClaim.points(), "Bono eco-ruta");
    }

    @GetMapping("/{id}")
    public User getUser(@PathVariable String id) {
        return userService.getUserById(id);
    }

    @GetMapping("/all")
    public List<User> getAllUsers() {
        return userService.getAllUsers();
    }

    @PostMapping("/{id}/redeem")
    public User redeemReward(@PathVariable String id, @RequestBody RewardRedemptionRequest request) {
        return userService.redeemReward(id, request);
    }

    @GetMapping("/{id}/ticket")
    public List<TrafficTicket> getUserReports(@PathVariable String id) {
        return userService.getAllTrafficTicketsByUserId(id);
    }

    @PostMapping("/{id}/ticketNew")
    public TrafficTicket addUserReport(@PathVariable String id,  @RequestBody CreateTicketDTO createTicketDTO ) {
        return userService.createTrafficTicket(id, createTicketDTO.parkingReportId(), createTicketDTO.plate(), createTicketDTO.infractionCode(), createTicketDTO.agentId(), createTicketDTO.description());
    }

    @GetMapping("/{id}/points-history")
    public List<PointTransaction> getPointHistory(@PathVariable String id) {
        return userService.getPointHistory(id);
    }

    @GetMapping("{id}/notifications")
    public List<Notification> getUserNotifications(@PathVariable String id) {
        return userService.getNotifications(id);
    }
}

