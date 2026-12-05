import java.math.BigDecimal;

/**
 * FlatDiscountStrategy
 */
public class FlatDiscountStrategy implements DiscountStrategy{

    private final BigDecimal discountAmount;

    public FlatDiscountStrategy(BigDecimal discountAmount){
        this.discountAmount = discountAmount;
    }

    
    @Override 
    public BigDecimal calculateDiscount(BigDecimal amount){
        if(amount.compareTo(discountAmount) == -1) return amount;
        return amount.subtract(discountAmount);
    }

    
}