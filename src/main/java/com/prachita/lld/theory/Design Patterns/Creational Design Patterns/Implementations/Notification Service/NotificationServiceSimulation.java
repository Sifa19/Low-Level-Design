/**
 * NotificationServiceSimulation
 */
public class NotificationServiceSimulation {

    public static void main(String[] args) {
        System.out.println("=== NOTIFICATION SERVICE SIMULATION ===");

        NotificationService service = new NotificationService();

        service.sendNotification("Email","Arpit","Welcome!!");
        service.sendNotification("SMS", "+91-9876543210", "Your OTP is 4829");
        service.sendNotification("WhatsApp", "+91-9876543210", "Order shipped!");
    }
}