import java.util.ArrayList;
import java.util.Random;


public class SubscribedWebsite {
    String url;
    private String frequency;
    private String channel;
    private ArrayList<Observer> observers;


    public SubscribedWebsite(String url, String frequency, String channel){
        this.url = url;
        this.frequency = frequency;
        this.channel = channel;
        observers = new ArrayList<>();
    }

    public void addObserver(Observer observer){
        observers.add(observer);
    }

    public void removeObserver(Observer observer){
        observers.remove(observer);
    }

    public void notifyObservers(){
        for (Observer observer : observers) {
            observer.update(url);
        }
    }

    public void notifyUpdate(){
        Random rand = new Random();
        int number = rand.nextInt(2);
        if(number == 0) {
            System.out.println("Website Updated");
            notifyObservers();
        }else{
            System.out.println("Website has no Updates");
        }
    }

    public String getUrl(){
        return url;
    }
}
