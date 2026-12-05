import java.math.BigDecimal;

/**
 * PercentageDiscountStrategy
 */
public class PercentageDiscountStrategy implements DiscountStrategy{

    private final BigDecimal percentage;

    public PercentageDiscountStrategy(BigDecimal percentage){
        this.percentage = percentage;
    }

    @Override 
    public BigDecimal calculateDiscount(BigDecimal amount){
        return amount.multiply(percentage).divide(BigDecimal.valueOf(100));
    }
    
}