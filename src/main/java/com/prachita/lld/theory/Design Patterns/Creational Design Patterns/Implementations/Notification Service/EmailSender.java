
/**
 * EmailSender
 */
public class EmailSender implements NotificationSender{

    @Override 
    public void send(String recipient,String message){
        System.out.println("Sending via Email" + " " + message+" to "+recipient);
    }
}