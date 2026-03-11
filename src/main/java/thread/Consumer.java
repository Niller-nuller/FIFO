package thread;

import buffer.DrinkBuffer;
import model.Drink;

public class Consumer implements Runnable {

    private final DrinkBuffer drinkBuffer;

    public Consumer(DrinkBuffer drinkBuffer) {

        this.drinkBuffer = drinkBuffer;
    }
    @Override
    public void run() {
        while (true) {
            Drink drink = drinkBuffer.take();

            if (drink != null) {
                System.out.println(" behandle " + drink.getDrinkName());
            }
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
}
