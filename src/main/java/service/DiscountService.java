package service;

import adapter.OrderSource;
import model.CompanyResult;
import model.Order;
import writer.ResultWriter;

import java.math.BigDecimal;
import java.util.*;

public class DiscountService {

    private final BigDecimal initialDiscount;
    private final BigDecimal discountStep;


    private final List<OrderSource> orderSources;
    private final DiscountCalculator calculator;
    private final ResultWriter resultWriter;

    public DiscountService(
            List<OrderSource> orderSources,
            DiscountCalculator calculator,
            ResultWriter resultWriter,
            BigDecimal initialDiscount,
            BigDecimal discountStep) {

        if (initialDiscount == null
                || initialDiscount.compareTo(BigDecimal.ZERO) < 0
                || initialDiscount.compareTo(BigDecimal.ONE) > 0) {
            throw new IllegalArgumentException(
                    "Начальная скидка должна быть от 0 до 1"
            );
        }

        if (discountStep == null
                || discountStep.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException(
                    "Шаг скидки не может быть отрицательным"
            );
        }

        this.orderSources = orderSources;
        this.calculator = calculator;
        this.resultWriter = resultWriter;
        this.initialDiscount = initialDiscount;
        this.discountStep = discountStep;
    }

    private List<Order> getAllOrders() {

        List<Order> allOrders = new ArrayList<>();

        for (OrderSource source : orderSources) {
            allOrders.addAll(source.readOrders());
        }

        allOrders.sort(Comparator.comparing(Order::getDateTime));

        return allOrders;

    }

    public void processOrders() {

        List<Order> orders = getAllOrders();
        BigDecimal currentDiscount = initialDiscount;

        Map<String, BigDecimal> companyTotals = new LinkedHashMap<>();

        for (Order order : orders) {
            BigDecimal cost = calculator.calculateOrderCost(order, currentDiscount);
            companyTotals.merge(
                    order.getCompanyName(),
                    cost,
                    BigDecimal::add
            );
            currentDiscount = currentDiscount
                    .subtract(discountStep)
                    .max(BigDecimal.ZERO);
        }

        List<CompanyResult> results = new ArrayList<>();

        for (Map.Entry<String, BigDecimal> entry : companyTotals.entrySet()) {
            results.add(new CompanyResult(entry.getKey(), entry.getValue()));
        }

        resultWriter.writeResults(results);

    }


}
