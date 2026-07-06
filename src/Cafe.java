
import java.util.LinkedList;
import java.util.List;

public class Cafe {
    private static List<String> ordersList = new LinkedList<>();

    public static List<String> getOrdersList() {
        return ordersList;
    }

    public void startCookingAndSelling() {
        Client client = new Client();
        Chef chef = new Chef();
        chef.start();
        client.start();
    }
}

