public class SMSObserver implements Observer {
    public void update(String url) {
        System.out.println("SMSObserver update: " + url);
    }
}
