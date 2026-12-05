import java.math.BigDecimal;

/**
 * DiscountStrategySimulation
 */
public class DiscountStrategySimulation {

    //cd "src/main/java/com/prachita/lld/theory/Design Patterns/Behavioral Design Patterns/Implementations/Discount Strategy"
    //javac *.java
    //java DiscountStrategySimulation

    public static void main(String[] args){
        BigDecimal amount = new BigDecimal("500");

        // DiscountStrategy strategy =new PercentageDiscountStrategy(new BigDecimal("10")); //450
        // DiscountStrategy strategy =new SubscriptionDiscountStrategy(new BigDecimal("10")); //50
        // DiscountStrategy strategy =new FirstOrderDiscountStrategy(new BigDecimal("10"),new BigDecimal("100"));//450
        // DiscountStrategy strategy = new FlatDiscountStrategy(new BigDecimal("10")); //10
        DiscountStrategy strategy = new NoDiscountStrategy(); //500
        
        PricingService pricingService = new PricingService(strategy);
        BigDecimal finalPrice = pricingService.calculateFinalPrice(amount);

        System.out.println(finalPrice); // 450.00
    }
}