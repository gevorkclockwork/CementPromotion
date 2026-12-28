package service;

import model.Order;

import java.math.BigDecimal;

public class DiscountCalculator {

    private final BigDecimal pricePerKg;

    public DiscountCalculator(BigDecimal pricePerKg) {
        if (pricePerKg == null || pricePerKg.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException(
                    "Цена за кг должна быть положительной"
            );
        }

        this.pricePerKg = pricePerKg;
    }

    public BigDecimal calculateOrderCost(Order order, BigDecimal discount) {

        BigDecimal discountMultiplier = BigDecimal.ONE.subtract(discount);

        return BigDecimal.valueOf(order.getQuantity())
                .multiply(pricePerKg)
                .multiply(discountMultiplier);
    }

}
