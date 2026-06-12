public class htmlcontent  implements Compare{

    @Override
    public boolean compares(SubscribedWebsite a, SubscribedWebsite b) {
        return a.getUrl().equals(b.getUrl());
    }
}
