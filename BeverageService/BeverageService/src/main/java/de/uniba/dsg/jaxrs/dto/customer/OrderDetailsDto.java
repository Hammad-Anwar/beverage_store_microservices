package de.uniba.dsg.jaxrs.dto.customer;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlRootElement;

import java.util.List;

@XmlRootElement(name = "order")
@XmlAccessorType(XmlAccessType.FIELD)
public class OrderDetailsDto {

    private int id;
    private List<OrderItemDetailsDto> items;
    private double total;
    private String status;

    public OrderDetailsDto() {}

    public OrderDetailsDto(int id,
                           List<OrderItemDetailsDto> items,
                           double total,
                           String status) {
        this.id     = id;
        this.items  = items;
        this.total  = total;
        this.status = status;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public List<OrderItemDetailsDto> getItems() {
        return items;
    }

    public void setItems(List<OrderItemDetailsDto> items) {
        this.items = items;
    }

    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {
        this.total = total;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
