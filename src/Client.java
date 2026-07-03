import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;


public class Client extends Thread{
    private List<Client> clientList = new ArrayList<>();

    public List<Client> getClientList() {
        return clientList;
    }

    @Override
    public void run() {
        for (int i = 1; i < 11; i++) {
            Client client = new Client();
            System.out.println("Клиент " + i + " зашел в кафе");
                if(Cafe.getReadyMeals().isEmpty()) {

                        System.out.println("Еды нет, посетитель " + i + " ожидает");
                        clientList.add(client);
                    try {
                        client.sleep(1000);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                    if(!Cafe.getReadyMeals().isEmpty()) {
                        int index = ThreadLocalRandom.current().nextInt(Cafe.getReadyMeals().size());
                        System.out.println("Клиент " + i + " съел " + Cafe.getReadyMeals().get(index));
                        Cafe.getReadyMeals().remove(index);
                    } else {
                        try {
                            client.sleep(1000);
                        } catch (InterruptedException e) {
                            throw new RuntimeException(e);
                        }
                        int index = ThreadLocalRandom.current().nextInt(Cafe.getReadyMeals().size());
                        System.out.println("Клиент " + i + " съел " + Cafe.getReadyMeals().get(index));
                        Cafe.getReadyMeals().remove(index);
                    }
            }
                else {
                    int index = ThreadLocalRandom.current().nextInt(Cafe.getReadyMeals().size());
                    System.out.println("Клиент " + i + " съел " + Cafe.getReadyMeals().get(index));
                    Cafe.getReadyMeals().remove(index);
                }

        }
    }
}
