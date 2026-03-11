package buffer;

import model.Drink;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class DrinkBuffer {

    private final List<Drink> drinkQueue = new ArrayList<Drink>();
    private final int maxSize;

    private final Lock lock = new ReentrantLock();
    private final Condition notFull = lock.newCondition();
    private final Condition notEmpty = lock.newCondition();

    public DrinkBuffer(int maxSize) {
        this.maxSize = maxSize;
    }
    public void put(Drink drink) {
        lock.lock();
        try{
            while (drinkQueue.size() == maxSize){
                System.out.println(Thread.currentThread().getName() + " venter fordi listen er fuld");
                notFull.await();
            }

            drinkQueue.add(drink);
            System.out.println(Thread.currentThread().getName() + " lage i listen " + drink.getDrinkName());
            notEmpty.signal();
        } catch(InterruptedException e){
            Thread.currentThread().interrupt();
        } finally {
            lock.unlock();
        }
    }
    public Drink take(){
        lock.lock();
        try{
            while (drinkQueue.isEmpty()){
                System.out.println(Thread.currentThread().getName() + " venter fordi listen er tom");
                notEmpty.await();
            }
            Drink drink = drinkQueue.removeFirst();
            System.out.println(Thread.currentThread().getName() + " tog fra listen " + drink.getDrinkName());

            notFull.signal();
            return drink;
        }catch(InterruptedException e){
            Thread.currentThread().interrupt();
            return null;
        } finally {
            lock.unlock();
        }
    }
}
