package DecoratorPattern;
import FactoryMethodPattern.Shipment;

public class GiftWrapDecorator extends ShipmentDecorator{
    public GiftWrapDecorator(Shipment wrappedShipment){
        super(wrappedShipment);
    }
    public String getInfo(){
        return super.getInfo() + "Gift wrapped";
    }
    public double getCost(){
        return super.getCost() + 50.0;
    }
    
}
