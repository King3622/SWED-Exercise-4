import java.util.ArrayList;
import java.util.Scanner;

public class WebsiteMonitor {
    private ArrayList<SubscribedWebsite> websites; //Diese Variable soll später eine ArrayListe sein.


    public WebsiteMonitor() {
        websites = new ArrayList<>();
    }

    public void register(String url, String frequency, String channel){
        SubscribedWebsite website = new SubscribedWebsite(url,frequency, channel);
        websites.add(website);
        System.out.println("Website registered: " + url);
    }

    public void getUpdates() {
        for (SubscribedWebsite website : websites) {
            System.out.println("Checking website: " + website.url);
            website.notifyUpdate();
        }
    }


    public String modifySub(String url){
        for (SubscribedWebsite website : websites) {
            if (website.url.equals(url)) {
                Scanner new_url = new Scanner(System.in);
                System.out.print("Enter new website url or type delete: ");
                String input = new_url.nextLine();
                if (input.equals("delete")) {
                    websites.remove(website);
                    System.out.println("Website deleted:" + url);
                } else {
                    website.url = new_url.nextLine();
                }
            }
        }
        return url;
    }
}
