public class Main {

    public static void main(String[] args) {
        WebsiteMonitor check = new WebsiteMonitor();

        check.register(
                "frauas.de",
                "daily",
                "email"
        );

        check.register(
                "youtube.com",
                "weekly",
                "sms"
        );
        check.getUpdates();
        System.out.println(
                check.modifySub("frauas.de")
        );
        System.out.println();
        check.getUpdates();
    }
}