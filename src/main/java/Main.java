import adapter.HashOrderAdapter;
import adapter.OrderSource;
import adapter.PipeOrderAdapter;
import service.DiscountCalculator;
import service.DiscountService;
import writer.FileResultWriter;
import writer.ResultWriter;

import java.math.BigDecimal;
import java.nio.file.Path;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        List<OrderSource> orderSources = List.of(
                new PipeOrderAdapter(Path.of("discount_day.txt")),
                new HashOrderAdapter(Path.of("discount_day_without_ext"))
        );

        DiscountCalculator calculator = new DiscountCalculator(new BigDecimal("100"));

        ResultWriter resultWriter = new FileResultWriter(Path.of("result.txt"));

        DiscountService discountService = new DiscountService(
                orderSources,
                calculator,
                resultWriter,
                new BigDecimal("0.50"),
                new BigDecimal("0.05")
        );

        discountService.processOrders();


    }


}
