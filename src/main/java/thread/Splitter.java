package thread;

import buffer.DrinkBuffer;
import model.Drink;

public class Splitter implements Runnable {
    private final DrinkBuffer mainBuffer;
    private final DrinkBuffer beerBuffer;
    private final DrinkBuffer sodaBuffer;

    public Splitter(DrinkBuffer mainBuffer, DrinkBuffer beerBuffer, DrinkBuffer sodaBuffer) {
        this.mainBuffer = mainBuffer;
        this.beerBuffer = beerBuffer;
        this.sodaBuffer = sodaBuffer;

    }

    @Override
    public void run() {
        while (true) {
            Drink drink = mainBuffer.take();
            if (drink == null) {
                continue;
            }
            if(drink.getDrinkName().equals("Beer")) {
                beerBuffer.put(drink);
                System.out.println("Splitter sendte " + drink.getDrinkName() + " til beerBuffer");
            }
            else if(drink.getDrinkName().equals("Soda")) {
                sodaBuffer.put(drink);
                System.out.println("Splitter sendte " + drink.getDrinkName() + " til sodaBuffer");
            }
            try{
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
}
