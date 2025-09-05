package ObserverPattern;
import java.util.ArrayList;
import java.util.List;
import DataModels.*;

public class OrderProcessor {
    
    private final List<OrderObserver> observers = new ArrayList<>();
    public void register(OrderObserver observer) {
        observers.add(observer);
    }
    public void unregister(OrderObserver observer){
        observers.remove(observer);

    }
    private void notifyobservers(Order order){
        for (OrderObserver observer : observers){
            observer.update(order);
        }
    }
    public void processOrder(Order order){
        System.out.println("\nProcessing order" + order.orderId() + "...");
        System.out.println("order Processed successfully.");

        notifyobservers(order);
    }
}
