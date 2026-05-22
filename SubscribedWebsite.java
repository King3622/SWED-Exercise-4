import java.util.ArrayList;
import java.util.Random;

public class SubscribedWebsite {
    String url;
    private String frequency;
    private String channel;

    public SubscribedWebsite(String url, String frequency, String channel){
        this.url = url;
        this.frequency = frequency;
        this.channel = channel;
    }

    public void notifyUpdate(){
        Random rand = new Random();
        int number = rand.nextInt(2);
        if(number == 0) {
            System.out.println("Website Updated");
            System.out.println("Notfication sent via " + channel);
        }else{
            System.out.println("Website has no Updates");
        }
    }
}
