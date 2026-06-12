public class EmailObserver implements Observer {
    public void update(String url){
        System.out.println("Notification via Email: " + url);
    }
}
