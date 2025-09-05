package FactoryMethodPattern;

public class StandardShipment implements Shipment{

    @Override
    public String getInfo() {
        return "Standard Deliverry";
    }

    @Override
    public double getCost() {
        return 50.0 ;
    }
    
}
