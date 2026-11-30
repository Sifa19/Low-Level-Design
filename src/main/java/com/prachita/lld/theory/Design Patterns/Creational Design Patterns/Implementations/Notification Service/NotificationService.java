/**
 * NotificationService
 */
public class NotificationService {

    public void sendNotification(String channel,String recipient,String message) {
        NotificationSender sender = NotificationSenderFactory.getSender(channel);
        sender.send(recipient, message);
    }
}