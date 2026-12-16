package writer;

import model.CompanyResult;

import java.io.IOException;
import java.math.RoundingMode;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;

public class FileResultWriter implements ResultWriter {

    private final Path filePath;

    public FileResultWriter(Path filePath) {
        this.filePath = filePath;
    }


    @Override
    public void writeResults(List<CompanyResult> results) {

        DecimalFormatSymbols symbols = new DecimalFormatSymbols();
        symbols.setGroupingSeparator(' ');
        symbols.setDecimalSeparator('.');

        DecimalFormat formatter = new DecimalFormat("#,##0.00", symbols);

        List<String> lines = results.stream().map(
                result -> result.getCompanyName() + " - " +
                        formatter.format(result.getTotalCost().setScale(2, RoundingMode.HALF_UP))).toList();

        try {
            Files.write(filePath, lines);
        } catch (IOException e) {
            throw new RuntimeException("Ошибка записи файла", e);
        }

    }
}
