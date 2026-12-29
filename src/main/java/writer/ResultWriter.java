package writer;

import model.CompanyResult;

import java.util.List;

public interface ResultWriter {
    void writeResults(List<CompanyResult> results);
}
