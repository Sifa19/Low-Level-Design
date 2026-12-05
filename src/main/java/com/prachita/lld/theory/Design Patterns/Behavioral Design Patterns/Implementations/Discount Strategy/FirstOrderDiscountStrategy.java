import java.math.BigDecimal;

/**
 * FirstOrderDiscountStrategy
 */
public class FirstOrderDiscountStrategy implements DiscountStrategy{

    private final BigDecimal discountRate;
    private final BigDecimal maxDiscount;

    public FirstOrderDiscountStrategy(BigDecimal discountRate,BigDecimal maxDiscount){
        this.discountRate = discountRate;
        this.maxDiscount = maxDiscount;
    }
    
    @Override 
    public BigDecimal calculateDiscount(BigDecimal amount){
        BigDecimal discount = amount.multiply(discountRate).divide(BigDecimal.valueOf(100));

        if(discount.compareTo(maxDiscount)>0) return  maxDiscount;

        return discount;
    }
}