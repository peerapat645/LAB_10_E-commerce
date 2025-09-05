package StrategyPattern;
import DataModels.*;

public class PercentageDiscount implements DiscountStrategy {
    private final double Percentage;

    public PercentageDiscount(double Percentage){
        this.Percentage = Percentage ;
    }

    @Override
    public double applyDiscount(Order order) {
        return order.getTotaPrice() * (1.0 - Percentage / 100.0);
    }

    
}
