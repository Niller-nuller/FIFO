package thread;

import buffer.DrinkBuffer;
import model.Beer;
import model.Drink;
import model.Soda;


public class Producer implements Runnable {

    private final DrinkBuffer drinkBuffer;

    public Producer(DrinkBuffer drinkBuffer) {
        this.drinkBuffer = drinkBuffer;
    }

    @Override
    public void run() {
        while (true) {
            Drink drink = getDrink();
            drinkBuffer.put(drink);
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }

    }
    private Drink getDrink(){
        int rand = getRandomNumber();
        if (rand <= 4){
            return new Beer("Beer");
        }else{
            return new Soda("Soda");
        }
    }
    private int getRandomNumber(){
        return (int)(Math.random()*10);
    }

}
