package de.uniba.dsg.jaxrs.dto;

import de.uniba.dsg.jaxrs.model.Crate;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

import java.util.List;

@XmlRootElement(name="crates")
@XmlAccessorType(XmlAccessType.FIELD)

public class CrateListXml {
    @XmlElement(name="crate")
    private List<Crate> crates;
    public CrateListXml() {}
    public CrateListXml(List<Crate> crates) { this.crates = crates; }
    public List<Crate> getCrates() { return crates; }
    public void setCrates(List<Crate> crates) { this.crates = crates; }
}