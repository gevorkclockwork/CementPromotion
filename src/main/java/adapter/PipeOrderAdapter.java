package adapter;

import model.Order;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class PipeOrderAdapter implements OrderSource {

    private final Path filePath;

    public PipeOrderAdapter(Path filePath) {
        this.filePath = filePath;
    }

    @Override
    public List<Order> readOrders() {
        List<Order> orders = new ArrayList<>();

        try {
            List<String> lines = Files.readAllLines(filePath);

            for (String line : lines) {
                String[] parts = line.split("\\|");

                LocalDateTime dateTime = LocalDateTime.parse(parts[0]);
                String companyName = parts[1];
                int quantity = Integer.parseInt(parts[2]);

                Order order = new Order(dateTime, companyName, quantity);
                orders.add(order);
            }

        } catch (IOException e) {
            throw new RuntimeException("Ошибка чтения файла", e);
        }

        return orders;
    }

}
