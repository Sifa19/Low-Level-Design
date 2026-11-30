/**
 * WhatsAppSender
 */
public class WhatsAppSender implements NotificationSender{

    @Override 
    public void send(String recipient,String message){
        System.out.println("Sending via Whatsapp" + " " + message+" to "+recipient);
    }
}