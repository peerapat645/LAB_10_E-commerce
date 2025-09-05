package DecoratorPattern;
import FactoryMethodPattern.Shipment;
import DataModels.*;

public class InsuranceDecorator extends ShipmentDecorator{
    private final Order order;

    public InsuranceDecorator(Shipment wrappedShipment, Order order) {
        super(wrappedShipment);
        this.order = order; 
    }

    public String getInfo(){
        return super.getInfo() + "+ Insurance";
    }
    public double getCost(){
        return super.getCost() + (order.getTotaPrice() * 0.10);
    }
}