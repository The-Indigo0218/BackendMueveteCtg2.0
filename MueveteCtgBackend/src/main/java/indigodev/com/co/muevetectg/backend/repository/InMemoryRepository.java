package indigodev.com.co.muevetectg.backend.repository;

import indigodev.com.co.muevetectg.backend.dto.ticket.InfractionDetails;
import indigodev.com.co.muevetectg.backend.model.*;
import indigodev.com.co.muevetectg.backend.model.report.CongestionReport;
import indigodev.com.co.muevetectg.backend.model.report.ParkingInfractionReport;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;


@Repository
public class InMemoryRepository {

    // ConcurrentHashMap para asegurar que sea seguro en entornos con múltiples hilos.
    private final Map<String, User> users = new ConcurrentHashMap<>();
    private final Map<String, CongestionReport> congestionReportMap = new ConcurrentHashMap<>();
    private final Map<String, DattAgent> dattAgents = new ConcurrentHashMap<>();
    private final Map<String, TrafficTicket> trafficTickets = new ConcurrentHashMap<>();
    private final Map<String, Reward> rewards = new ConcurrentHashMap<>();
    private final Map<String, InfractionDetails> infractionDetails;
    private final Map<String, ParkingInfractionReport> parkingInfractionReportMap = new ConcurrentHashMap<>();
    private final Map<String, PointTransaction> pointTransactions = new ConcurrentHashMap<>();
    private final Map<String, Notification> notifications = new ConcurrentHashMap<>();

    @Autowired
    public InMemoryRepository( Map<String, InfractionDetails> infractionDetails) {
        this.infractionDetails = infractionDetails;
        // --- DATOS DE PRUEBA PARA EL DEMO ---

        // Agentes
        DattAgent agent1 = new DattAgent("A001", "12345", "Carlos", "Rojas", true);
        DattAgent agent2 = new DattAgent("A002", "67890", "Ana", "Perez", true);
        dattAgents.put(agent1.getId(), agent1);
        dattAgents.put(agent2.getId(), agent2);

        // Usuarios
        User user1 = User.builder()
                .id("U001")
                .cedula("112233")
                .name("Lucia")
                .lastname("Gomez")
                .age(28)
                .email("lucia@email.com")
                .phone("3001234567")
                .points(50)
                .build();

        User user2 = User.builder()
                .id("U002")
                .cedula("2112")
                .name("Juan")
                .lastname("Martinez")
                .age(20)
                .email("juanM@email.com")
                .phone("3205478899")
                .points(50)
                .build();
        user1.getPlates().add("JGN001");
        users.put(user1.getId(), user1);
        users.put(user2.getId(), user2);

        // --- REPORTES ESTRATÉGICOS PARA EL DEMO ---

        // --- CÓDIGO CORREGIDO (COPIA Y PEGA ESTO) ---


// ... dentro del constructor ...

// --- REPORTES ESTRATÉGICOS PARA EL DEMO ---

// ESCENARIO 1: Bloqueo en la Av. Pedro de Heredia
        CongestionReport reporteEscenario1 = CongestionReport.builder()
                .id("ESC1")
                .location("Bloqueo en Av. Pedro de Heredia, cerca del Pie de la Popa")
                .latitude(10.420)
                .longitude(-75.535)
                .status("Pendiente")
                .createdAt(LocalDateTime.now()) // Campo heredado de BaseReport
                .issue("Manifestación bloqueando la vía")
                .impact("Alto")
                .isVirtual(false)
                .dattAgents(new ArrayList<>())
                .build();
        congestionReportMap.put(reporteEscenario1.getId(), reporteEscenario1);

// ESCENARIO 2: Bloqueo en la salida de Bocagrande
        CongestionReport reporteEscenario2 = CongestionReport.builder()
                .id("ESC2")
                .location("Accidente grave en Av. Blas de Lezo")
                .latitude(10.415)
                .longitude(-75.551)
                .status("Pendiente")
                .createdAt(LocalDateTime.now()) // Campo heredado de BaseReport
                .issue("Accidente Múltiple")
                .impact("Alto")
                .isVirtual(false)
                .dattAgents(new ArrayList<>())
                .build();
        congestionReportMap.put(reporteEscenario2.getId(), reporteEscenario2);

    // 1. Create test TrafficTickets
        TrafficTicket t1 = TrafficTicket.builder()
                .id("TICKET-001")
                .infractionCode("C1")
                .description(infractionDetails.get("C1").description())
                .date(LocalDateTime.now())
                .fineAmount(infractionDetails.get("C1").fixedFineAmount())
                .status("Pendiente")
                .category(infractionDetails.get("C1").category())
                .assignedByAgentId("A001")
                .agentInfractionDescription("Dejo el vehiculo mal estacionado en una acera")
                .userId("U001")
                .plate("XYZ-123")
                .build();



        TrafficTicket t2 = TrafficTicket.builder()
                .id("TICKET-002")
                .infractionCode("A1")
                .description(infractionDetails.get("A1").description())
                .date(LocalDateTime.now())
                .fineAmount(infractionDetails.get("A1").fixedFineAmount())
                .status("Pendiente")
                .category(infractionDetails.get("A1").category())
                .assignedByAgentId("A001")
                .agentInfractionDescription("El usuario pasa al carril derecho")
                .userId("U002")
                .build();

        TrafficTicket t3 = TrafficTicket.builder()
                .id("TICKET-003")
                .infractionCode("B1")
                .description(infractionDetails.get("B1").description())
                .date(LocalDateTime.now())
                .fineAmount(infractionDetails.get("B1").fixedFineAmount())
                .status("Pendiente")
                .category(infractionDetails.get("B1").category())
                .assignedByAgentId("A002")
                .agentInfractionDescription("La persona alega que si tiene licencia, pero que no la tiene consigo")
                .userId("U001")
                .build();

        trafficTickets.put(t1.getId(), t1);
        trafficTickets.put(t2.getId(), t2);
        trafficTickets.put(t3.getId(), t3);

        //Assign some trafficTicket at user A001
        user1.getTickets().add(t1);
        user1.getTickets().add(t2);
        user1.getTickets().add(t3);


        // Recompensa 1: Descuento Gastronómico (Alianza Comercial)
        Reward r1 = new Reward(
                "REW-001",
                "Restaurante La Cevichera",
                "15% de descuento en el total de tu cuenta",
                120, // Un costo en puntos que se sienta alcanzable
                "Válido de lunes a jueves. No acumulable con otras promociones. Presentar código QR generado en la app."
        );

        // Recompensa 2: Beneficio Directo de Movilidad (Alianza Estratégica)
        Reward r2 = new Reward(
                "REW-002",
                "Parqueaderos del Centro Histórico",
                "1 hora de parqueo GRATIS",
                60, // Un costo menor para una recompensa de uso frecuente
                "Válido únicamente en los parqueaderos de la red 'Muevete CTG'. Sujeto a disponibilidad."
        );

        // Recompensa 3: Beneficio Cívico (Alianza con el DATT)
        Reward r3 = new Reward(
                "REW-003",
                "Tránsito de Cartagena (DATT)",
                "50% de descuento en comparendo por mal parqueo (C02)",
                100, // Un gran valor a cambio de puntos y educación
                "Exclusivo para infracciones tipo C02. Requiere la finalización exitosa del mini-curso de normas de estacionamiento en la app."
        );

        rewards.put(r1.getId(), r1);
        rewards.put(r2.getId(), r2);
        rewards.put(r3.getId(), r3);

        //Parking report
//       ParkingInfractionReport pr = new ParkingInfractionReport()
    }

    public CongestionReport saveReport(CongestionReport congestionReport) {
          congestionReportMap.put(congestionReport.getId(), congestionReport);
        return congestionReport;
    }

    public Optional<CongestionReport> findReportById(String id) {
        return Optional.ofNullable(congestionReportMap.get(id));
    }

    public List<CongestionReport> findAllActiveReports() {
        return congestionReportMap.values().stream()
                .filter(report -> !"Solucionado".equalsIgnoreCase(report.getStatus()))
                .toList();
    }

    public Optional<User> findUserById(String id) {
        return Optional.ofNullable(users.get(id));
    }

    public User saveUser(User user) {
        users.put(user.getId(), user);
        return user;
    }

    public Optional<DattAgent> findAgentById(String id) {
        return Optional.ofNullable(dattAgents.get(id));
    }

    public List<DattAgent> findAllAgents() {
        return new ArrayList<>(dattAgents.values());
    }

    public List<User> findAllUsers() {
        return new ArrayList<>(users.values());
    }

    public void deleteReportById(String id) {
        congestionReportMap.remove(id);
    }

    public Optional<Reward> findRewardById(String id) {
        return Optional.ofNullable(rewards.get(id));
    }

    public List<Reward> findAllRewards() {
        return new ArrayList<>(rewards.values());
    }

    public List<CongestionReport> findReportsByStatus(String status) {
        return status != null ? congestionReportMap.values().stream()
                .filter(report -> status.equalsIgnoreCase(report.getStatus()))
                .toList() : new ArrayList<>(congestionReportMap.values());
    }

    public List<TrafficTicket> findTicketsByUserId(String id) {
        return  trafficTickets.values().stream()
                .filter(trafficTicket -> trafficTicket.getUserId().contains(id))
                .toList();
    }

    public Optional<InfractionDetails> getInfractionDetailsById(String id) {
        return Optional.ofNullable(infractionDetails.get(id));
    }

    public TrafficTicket saveTrafficTicket(TrafficTicket trafficTicket) {
         trafficTickets.put(trafficTicket.getId(), trafficTicket);
         return trafficTicket;
    }

    public ParkingInfractionReport saveParkingReport(ParkingInfractionReport parkingInfractionReport) {
        parkingInfractionReportMap.put(parkingInfractionReport.getId(), parkingInfractionReport);
        return parkingInfractionReport;
    }

    public Optional<ParkingInfractionReport> findParkingReportById(String id) {
        return Optional.ofNullable(parkingInfractionReportMap.get(id));
    }

    public Optional<User> findUserByPlate(String plate) {
        return users.values().stream().filter(user -> user.getPlates().contains(plate)).findFirst();
    }

    public Optional<TrafficTicket> findTrafficTicketById(String id) {
        return Optional.ofNullable(trafficTickets.get(id));
    }

    public Optional<TrafficTicket> findTicketByIdAndUserId(String ticketId, String userId) {
        TrafficTicket ticket = trafficTickets.get(ticketId);
        if (ticket != null && ticket.getUserId().equals(userId)) {
            return Optional.of(ticket);
        }
        return Optional.empty();
    }

    public PointTransaction savePointTransaction(PointTransaction pointTransaction) {
         pointTransactions.put(pointTransaction.getId(), pointTransaction );
         return pointTransaction;
    }

    public List<PointTransaction> findTransactionsByUserId(String userId) {
        return pointTransactions.values().stream()
                .filter(tx -> tx.getUserId().equals(userId))
                .sorted(Comparator.comparing(PointTransaction::getTimestamp).reversed())
                .toList();
    }

    public Notification saveNotification(Notification notification) {
        notifications.put(notification.getId(), notification);
        return notification;
    }

    public List<Notification> findNotificationsByUserId(String userId) {
        return notifications.values().stream()
                .filter(noti -> noti.getUserId().equalsIgnoreCase(userId))
                .sorted(Comparator.comparing(Notification::getTimestamp).reversed())
                .toList();
    }

}