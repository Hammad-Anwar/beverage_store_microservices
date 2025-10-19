package de.uniba.dsg.jaxrs.dto.customer;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
public class OrderItemDto {

    @NotNull(message = "beverageId must not be null")
    private Integer beverageId;

    @NotNull(message = "quantity must not be null")
    @Min(value = 1, message = "quantity must be at least 1")
    private Integer quantity;

    @NotBlank(message = "type must be non‐blank (\"bottle\" or \"crate\")")
    private String type;

    public OrderItemDto() {}

    public OrderItemDto(Integer beverageId, Integer quantity, String type) {
        this.beverageId = beverageId;
        this.quantity   = quantity;
        this.type       = type;
    }

    public Integer getBeverageId() {
        return beverageId;
    }

    public void setBeverageId(Integer beverageId) {
        this.beverageId = beverageId;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }
}
