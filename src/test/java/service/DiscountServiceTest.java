
package service;

import adapter.OrderSource;
import model.CompanyResult;
import model.Order;
import writer.ResultWriter;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

import static org.junit.jupiter.api.Assertions.assertEquals;

class DiscountServiceTest {

    private List<CompanyResult> processOrders(
            List<Order> orders,
            BigDecimal initialDiscount,
            BigDecimal discountStep) {

        AtomicReference<List<CompanyResult>> result =
                new AtomicReference<>();

        OrderSource source = () -> orders;
        ResultWriter writer = result::set;

        DiscountCalculator calculator =
                new DiscountCalculator(new BigDecimal("100"));

        DiscountService service = new DiscountService(
                List.of(source),
                calculator,
                writer,
                initialDiscount,
                discountStep
        );

        service.processOrders();

        return result.get();
    }

    @Test
    void shouldSortOrdersByDateTime() {

        List<Order> orders = List.of(
                new Order(
                        LocalDateTime.parse("2026-01-02T10:00:00"),
                        "Company A", 1
                ),
                new Order(
                        LocalDateTime.parse("2026-01-02T09:00:00"),
                        "Company B", 1
                )
        );

        List<CompanyResult> results = processOrders(
                orders,
                new BigDecimal("0.5"),
                new BigDecimal("0.1")
        );

        assertEquals("Company B", results.get(0).getCompanyName());
        assertEquals("Company A", results.get(1).getCompanyName());

        assertEquals(
                0,
                results.get(0).getTotalCost()
                        .compareTo(new BigDecimal("50"))
        );

        assertEquals(
                0,
                results.get(1).getTotalCost()
                        .compareTo(new BigDecimal("60"))
        );
    }

    @Test
    void shouldNotAllowDiscountBelowZero() {

        List<Order> orders = List.of(
                new Order(LocalDateTime.parse("2026-01-02T09:00:00"),
                        "Company A", 1),
                new Order(LocalDateTime.parse("2026-01-02T10:00:00"),
                        "Company A", 1),
                new Order(LocalDateTime.parse("2026-01-02T11:00:00"),
                        "Company A", 1)
        );

        List<CompanyResult> results = processOrders(
                orders,
                new BigDecimal("0.1"),
                new BigDecimal("0.2")
        );

        assertEquals(
                0,
                results.get(0).getTotalCost()
                        .compareTo(new BigDecimal("290"))
        );
    }

    @Test
    void shouldSumOrdersOfSameCompany() {

        List<Order> orders = List.of(
                new Order(LocalDateTime.parse("2026-01-02T09:00:00"),
                        "Company A", 2),
                new Order(LocalDateTime.parse("2026-01-02T10:00:00"),
                        "Company A", 3)
        );

        List<CompanyResult> results = processOrders(
                orders,
                BigDecimal.ZERO,
                BigDecimal.ZERO
        );

        assertEquals(1, results.size());
        assertEquals("Company A", results.get(0).getCompanyName());

        assertEquals(
                0,
                results.get(0).getTotalCost()
                        .compareTo(new BigDecimal("500"))
        );
    }
}

