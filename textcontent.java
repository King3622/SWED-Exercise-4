public class textcontent implements Compare {

    @Override
    public boolean compares(SubscribedWebsite a, SubscribedWebsite b) {
        return a.getUrl().equalsIgnoreCase(b.getUrl());
    }
}
