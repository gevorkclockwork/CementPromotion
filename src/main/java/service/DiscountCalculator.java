package service;

import model.Order;

import java.math.BigDecimal;

public class DiscountCalculator {

    private final BigDecimal pricePerKg;

    public DiscountCalculator(BigDecimal pricePerKg) {
        this.pricePerKg = pricePerKg;
    }

    public BigDecimal calculateOrderCost(Order order, BigDecimal discount) {

        BigDecimal discountMultiplier = BigDecimal.ONE.subtract(discount);

        return BigDecimal.valueOf(order.getQuantity())
                .multiply(pricePerKg)
                .multiply(discountMultiplier);
    }

}
