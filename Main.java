public class Main {

    public static void main(String[] args) {
        WebsiteMonitor check = new WebsiteMonitor();
        check.register("frauas.de", "daily", "email");
        check.register("youtube.com", "weekly", "sms");
        check.getUpdates();

        check.setcompare(new contentsize());

        check.compareWebsites("frauas.de", "frauas.de");

        check.setcompare(new htmlcontent());

        check.compareWebsites("frauas.de", "youtube.com");

        check.setcompare(new textcontent());

        check.compareWebsites("frauas.de", "youtube.com");
    }
}