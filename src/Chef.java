import java.util.LinkedList;
import java.util.List;

public class Chef extends Thread {
    private static List<String> readyMealsCount = new LinkedList<>();

    public static List<String> getReadyMealsCount() {
        return readyMealsCount;
    }

    public void coocking(String orders) {
        Cafe.getOrdersList().add(orders);
    }

    @Override
    public void run() {
        while (readyMealsCount.size() < 10) {
            synchronized (Cafe.getOrdersList()) {
                String order = Orders.getRandomState();
                Chef chef = new Chef();
                chef.coocking(order);
                readyMealsCount.add(order);
                System.out.println("Шеф пригтовоил " + order);
                Cafe.getOrdersList().notifyAll();
                try {
                    Thread.sleep(2000);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        }
    }
}
