package FactoryMethodPattern;

public class ExpressShipment implements Shipment{

    @Override
    public String getInfo() {
        return "Express Deliverry";
    }

    @Override
    public double getCost() {
        return 150.0;
    }

}
