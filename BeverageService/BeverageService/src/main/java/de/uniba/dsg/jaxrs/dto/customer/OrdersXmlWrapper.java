package de.uniba.dsg.jaxrs.dto.customer;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import java.util.List;

@XmlRootElement(name="orders")
@XmlAccessorType(XmlAccessType.FIELD)
public class OrdersXmlWrapper {
    @XmlElement(name="order")
    private List<OrderDetailsDto> orders;

    // JAXB needs a no-arg ctor
    public OrdersXmlWrapper() {}
    public OrdersXmlWrapper(List<OrderDetailsDto> orders) {
        this.orders = orders;
    }

    public List<OrderDetailsDto> getOrders() { return orders; }
    public void setOrders(List<OrderDetailsDto> orders) { this.orders = orders; }
}
