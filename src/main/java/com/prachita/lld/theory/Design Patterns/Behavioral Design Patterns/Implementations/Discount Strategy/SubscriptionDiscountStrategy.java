import java.math.BigDecimal;

/**
 * SubscriptionDiscountStrategy
 */
public class SubscriptionDiscountStrategy implements DiscountStrategy{


    private final BigDecimal discountRate;

    public SubscriptionDiscountStrategy(BigDecimal discountRate){
        this.discountRate =discountRate;
    }

    @Override 
    public BigDecimal calculateDiscount(BigDecimal amount){
       BigDecimal discountAmount =  amount.multiply(discountRate).divide(BigDecimal.valueOf(100));
       
       if(amount.compareTo(discountAmount) == -1) return amount;
       return amount.subtract(discountAmount);
    
    }

    
}