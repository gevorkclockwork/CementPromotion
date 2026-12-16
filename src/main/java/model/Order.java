package model;

import java.time.LocalDateTime;

public class Order {

    private final LocalDateTime dateTime;
    private final String companyName;
    private final int quantity;

    public Order(LocalDateTime dateTime, String companyName, int quantity) {
        this.dateTime = dateTime;
        this.companyName = companyName;
        this.quantity = quantity;
    }

    public LocalDateTime getDateTime() {
        return dateTime;
    }

    public String getCompanyName() {
        return companyName;
    }

    public int getQuantity() {
        return quantity;
    }

}
