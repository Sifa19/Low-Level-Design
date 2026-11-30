import java.math.BigDecimal;

/**
 * DiscountStrategy
 */
public interface DiscountStrategy {
    BigDecimal calculateDiscount(BigDecimal amount);
}