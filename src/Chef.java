public class Chef extends Thread{

    @Override
    public void run() {
        for (int i = 0; i < 10; i++) {
            String orders = Orders.getRandomState();
            Cafe.getReadyMeals().add(orders);
        System.out.println("Шеф приготовил " + orders);
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        }
    }
}
