import java.math.BigDecimal;

/**
 * NoDiscountStrategy
 */
public class NoDiscountStrategy implements DiscountStrategy{

    @Override 
    public BigDecimal calculateDiscount(BigDecimal amount){
        return BigDecimal.ZERO;
    }
    
}