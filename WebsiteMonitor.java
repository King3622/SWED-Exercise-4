import java.util.ArrayList;
import java.util.Scanner;

public class WebsiteMonitor {
    private ArrayList<SubscribedWebsite> websites; //Diese Variable soll später eine ArrayListe sein.
    private Compare compare;


    public WebsiteMonitor() {
        websites = new ArrayList<>();
    }

    public void register(String url, String frequency, String channel){
        SubscribedWebsite website = new SubscribedWebsite(url,frequency, channel);
        if(channel.equalsIgnoreCase("email")) {
            website.addObserver(new EmailObserver());
        }
        else if(channel.equalsIgnoreCase("sms")) {
            website.addObserver(new SMSObserver());
        }

        websites.add(website);
        System.out.println("Website registered: " + url);
    }

    public void setcompare(Compare compare) {
        this.compare = compare;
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
                    website.url = input;
                }
            }
        }
        return url;
    }
    public void compareWebsites(String url1, String url2) {
        SubscribedWebsite first = null;
        SubscribedWebsite second = null;
        for (SubscribedWebsite website : websites) {
            if(website.getUrl().equals(url1)) {
                first = website;
            }
            if(website.getUrl().equals(url2)) {
                second = website;
            }
        }
        if(first != null && second != null && compare != null) {
            boolean result = compare.compares(first, second);
            System.out.println("Result of Comparison: " + result);
        }
    }
}
