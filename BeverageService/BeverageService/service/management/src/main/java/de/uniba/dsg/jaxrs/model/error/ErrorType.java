package de.uniba.dsg.jaxrs.model.error;

import jakarta.xml.bind.annotation.XmlEnum;

@XmlEnum(String.class)
public enum ErrorType {
    INVALID_PARAMETER,
    NOT_FOUND,
    FORBIDDEN
}