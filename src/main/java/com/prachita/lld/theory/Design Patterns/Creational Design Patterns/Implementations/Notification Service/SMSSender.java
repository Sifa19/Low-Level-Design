
/**
 * SMSSender
 */
public class SMSSender implements NotificationSender{

    @Override 
    public void send(String recipient,String message){
        System.out.println("Sending via SMS" + " " + message+" to "+recipient);
    }
}