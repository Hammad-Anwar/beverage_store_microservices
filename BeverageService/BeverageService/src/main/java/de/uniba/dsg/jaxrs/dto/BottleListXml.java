package de.uniba.dsg.jaxrs.dto;

import de.uniba.dsg.jaxrs.model.Bottle;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

import java.util.List;

@XmlRootElement(name="bottles")
@XmlAccessorType(XmlAccessType.FIELD)

public class BottleListXml {
    @XmlElement(name="bottle")
    private List<Bottle> bottles;
    public BottleListXml() {}
    public BottleListXml(List<Bottle> bottles) { this.bottles = bottles; }
    public List<Bottle> getBottles() { return bottles; }
    public void setBottles(List<Bottle> bottles) { this.bottles = bottles; }
}