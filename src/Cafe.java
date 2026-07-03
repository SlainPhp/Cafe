import java.util.ArrayList;
import java.util.List;

public class Cafe {
    private static List<String> readyMeals = new ArrayList<>();

    public static synchronized List<String> getReadyMeals() {
        return readyMeals;
    }

    public void startCookingAndSelling() {
        Client client = new Client();
        Chef chef = new Chef();
        chef.start();
        client.start();
    }
}

