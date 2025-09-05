import ObserverPattern.*;
import StrategyPattern.*;
import java.util.List;
import DataModels.*;
import DecoratorPattern.*;
import FactoryMethodPattern.Shipment;
import FactoryMethodPattern.ShipmentFactory;
import ObserverPattern.*;

public class test {
    public static void main(String[] args) {
        System.out.println("----E-commerce----");

        // --- 1. Setup ---
        Product laptop = new Product("P001", "Laptop", 30000.0);
        Product mouse = new Product("P002", "Mouse", 800.0);
        Order myOrder = new Order("ORD-001", List.of(laptop, mouse), "customer@example.com");

        OrderCalculator calculator = new OrderCalculator();
        ShipmentFactory shipmentFactory = new ShipmentFactory();
        OrderProcessor orderProcessor = new OrderProcessor();

        InventoryService inventory = new InventoryService();
        EmailService emailer = new EmailService();
        orderProcessor.register(inventory);
        orderProcessor.register(emailer);

        System.out.println("\n-- 2. Testing Strategy Pattern (Discounts) ---");
        double originalPrice = myOrder.getTotaPrice();
        System.out.println("Original Price: " + originalPrice);

        DiscountStrategy tenPercentOff = new PercentageDiscount(10);
        double priceAfterPercentage = calculator.calculateFinaLOrice(myOrder, tenPercentOff);
        System.out.println("Price with 10% discount: " + priceAfterPercentage);

        DiscountStrategy fiveHundredOff = new FixedDiscount(500);
        double priceAfterFixed = calculator.calculateFinaLOrice(myOrder, fiveHundredOff);
        System.out.println("Price with 500 THB discount: " + priceAfterFixed);

        System.out.println("\n--- 3. Testing Factory and Decorator Patterns (Shipment) ---");
        // สร้างการจัดส่งแบบมาตรฐาน
        Shipment standardShipment = shipmentFactory.createShipent("STANDARD");
        System.out.println("Base Shipment: " + standardShipment.getInfo() + ", Cost: " + standardShipment.getCost());

        // "ห่อ" ด้วยบริการห่อของขวัญ
        Shipment giftWrapped = new GiftWrapDecorator(standardShipment);
        System.out.println("Deprecated: " + giftWrapped.getInfo() + ", Cost: " + giftWrapped.getCost());

        // "ห่อ" ทับด้วยบริการประกันสินค้า
        Shipment fullyLoaded  = new InsuranceDecorator(giftWrapped, myOrder);
        System.out.println("Fully Deprecated: " + fullyLoaded.getInfo() + ", Cost: " + fullyLoaded.getCost());

        System.out.println("\n--- 4. Printing Final Summary ---");
        double finalPrice = priceAfterPercentage; // สมมติว่าใช้ส่วนลด 10%
        double totalCost = finalPrice + fullyLoaded.getCost();
        System.out.println("Final price after discount: " + finalPrice);
        System.out.println("Final shipment cost: " + fullyLoaded.getCost());
        System.out.println("TOTAL TO PAY: " + totalCost);
        
        // --- 5. Testing Observer Pattern (Processing Order) ---
        orderProcessor.processOrder(myOrder);
    }
}