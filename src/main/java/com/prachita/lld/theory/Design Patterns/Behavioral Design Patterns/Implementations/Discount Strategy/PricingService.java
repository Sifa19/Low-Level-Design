import java.math.BigDecimal;

/**
 * PricingService
 */
public class PricingService {

    private DiscountStrategy discountStrategy;

    public PricingService(DiscountStrategy discountStrategy) {
        this.discountStrategy = discountStrategy;
    }

    public BigDecimal calculateFinalPrice(BigDecimal amount) {
        BigDecimal discount = discountStrategy.calculateDiscount(amount);
        return amount.subtract(discount);
    }
}