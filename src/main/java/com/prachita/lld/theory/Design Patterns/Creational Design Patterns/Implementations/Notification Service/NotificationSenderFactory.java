
/**
 * NotificationSenderFactory
 */
public class NotificationSenderFactory {

    public static NotificationSender getSender(String channel){

        if(channel.equalsIgnoreCase("Email")) return new EmailSender();
        else if(channel.equalsIgnoreCase("WhatsApp")) return new WhatsAppSender();
        else if(channel.equalsIgnoreCase("SMS")) return new SMSSender();
        
        throw new IllegalArgumentException("Unsupported notification channel");
    }
}