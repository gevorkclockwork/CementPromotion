
package adapter;

import model.Order;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;

public class HashOrderAdapter implements OrderSource {

    private final Path filePath;

    public HashOrderAdapter(Path filePath) {
        this.filePath = filePath;
    }

    @Override
    public List<Order> readOrders() {
        List<Order> orders = new ArrayList<>();

        try {
            List<String> lines = Files.readAllLines(filePath);

            for (int i = 0; i < lines.size(); i++) {
                String line = lines.get(i);

                if (line.isBlank()) {
                    continue;
                }

                String[] parts = line.split("#", -1);

                if (parts.length != 3) {
                    throw new IllegalArgumentException(
                            "Неверное количество полей: файл "
                                    + filePath + ", строка " + (i + 1)
                    );
                }

                try {
                    LocalDateTime dateTime =
                            LocalDateTime.parse(parts[0].trim());

                    String companyName = parts[1].trim();

                    int quantity =
                            Integer.parseInt(parts[2].trim());

                    if (companyName.isEmpty() || quantity <= 0) {
                        throw new IllegalArgumentException(
                                "Некорректные данные: файл "
                                        + filePath + ", строка " + (i + 1)
                        );
                    }

                    orders.add(new Order(
                            dateTime, companyName, quantity
                    ));

                } catch (DateTimeParseException | NumberFormatException e) {
                    throw new IllegalArgumentException(
                            "Ошибка данных: файл "
                                    + filePath + ", строка " + (i + 1),
                            e
                    );
                }
            }

        } catch (IOException e) {
            throw new RuntimeException(
                    "Ошибка чтения файла: " + filePath, e
            );
        }

        return orders;
    }
}
