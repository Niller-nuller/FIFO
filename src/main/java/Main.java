import buffer.DrinkBuffer;
import thread.Producer;
import thread.Splitter;
import java.util.function.Consumer;

public class Main {

    public static void main(String[] args) {
        DrinkBuffer mainBuffer = new DrinkBuffer(5);
        DrinkBuffer beerBuffer = new DrinkBuffer(5);
        DrinkBuffer sodaBuffer = new DrinkBuffer(5);
        Thread producer = new Thread(new Producer(mainBuffer));
        Thread splitter = new Thread(new Splitter(mainBuffer, beerBuffer, sodaBuffer));
        Thread beerConsumer = new Thread(new thread.Consumer(beerBuffer));
        Thread sodaConsumer = new Thread(new thread.Consumer(sodaBuffer));

        producer.start();
        splitter.start();
        beerConsumer.start();
        sodaConsumer.start();
    }
}
