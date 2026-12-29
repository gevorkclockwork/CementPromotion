package model;

import java.math.BigDecimal;

public class CompanyResult {

    private final String companyName;
    private final BigDecimal totalCost;

    public CompanyResult(String companyName, BigDecimal totalCost) {
        this.companyName = companyName;
        this.totalCost = totalCost;
    }

    public String getCompanyName() {
        return companyName;
    }

    public BigDecimal getTotalCost() {
        return totalCost;
    }
}
