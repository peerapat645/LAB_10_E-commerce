package StrategyPattern;
import DataModels.*;

public class OrderCalculator {
    public double calculateFinaLOrice(Order order,
                        DiscountStrategy strategy){
            return strategy.applyDiscount(order);
}
}
