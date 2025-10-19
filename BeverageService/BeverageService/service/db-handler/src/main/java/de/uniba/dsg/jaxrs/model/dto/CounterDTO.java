package de.uniba.dsg.jaxrs.model.dto;

import org.bson.types.ObjectId;

public class CounterDTO {
    public String id;
    public int seq;

    public CounterDTO() {}

    public CounterDTO(final ObjectId id, final int seq) {
        this.seq = seq;
    }

    public String getId() {
        return this.id;
    }

    public void setSeq(final int seq) {
        this.seq = seq;
    }

    public int getSeq() {
        return this.seq;
    }
}
