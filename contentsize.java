public class contentsize implements Compare{

    public boolean compares(SubscribedWebsite a, SubscribedWebsite b) {
        return a.getUrl().length() == b.getUrl().length();
    }
}
