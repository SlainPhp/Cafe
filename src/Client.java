import java.util.concurrent.ThreadLocalRandom;

public class Client extends Thread {
    @Override
    public void run() {
        int i = 0;
        while (true) {
            synchronized (Cafe.getOrdersList()) {
                i++;
                System.out.println("Клиент  " + i + " зашел в кафе");
                if (Cafe.getOrdersList().isEmpty()) {
                    System.out.println("Еды нет, клиент " + i + " ждет");
                    try {
                        Cafe.getOrdersList().wait();
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                }
                if (!Cafe.getOrdersList().isEmpty()) {
                     int index = ThreadLocalRandom.current().nextInt(Cafe.getOrdersList().size());

                    System.out.println("Клиент " + i  + " съел " + Cafe.getOrdersList().get(index));
                    Cafe.getOrdersList().remove(index);
                }
                if (Chef.getReadyMealsCount().size() >= 10 && Cafe.getOrdersList().isEmpty()) {
                    System.out.println("Повар закончил, еды больше нет");
                    break;
                }
            }
        }
    }
}




