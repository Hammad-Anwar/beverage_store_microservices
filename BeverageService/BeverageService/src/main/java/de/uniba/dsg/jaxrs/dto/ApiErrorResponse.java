package de.uniba.dsg.jaxrs.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
@XmlRootElement(name = "apiErrors")
public class ApiErrorResponse {
    private String message;

    @XmlElement(name = "apiErrors")
    @JsonProperty("apiErrors")
    private List<ValidationError> validationErrors;

    public ApiErrorResponse() { }

    public ApiErrorResponse(String message) {
        this.message = message;
    }

    public ApiErrorResponse(List<ValidationError> validationErrors) {
        this.validationErrors = validationErrors;
    }

    public String getMessage() {
        return message;
    }
    public void setMessage(String message) {
        this.message = message;
    }

    public List<ValidationError> getValidationErrors() {
        return validationErrors;
    }
    public void setValidationErrors(List<ValidationError> validationErrors) {
        this.validationErrors = validationErrors;
    }

    /** Reuse your inner ValidationError class here */
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static class ValidationError {
        private String message;

        public ValidationError() { }

        public ValidationError( String message) {
            this.message      = message;
        }
        public String getMessage() {
            return message;
        }
        public void setMessage(String message) {
            this.message = message;
        }
    }
}
