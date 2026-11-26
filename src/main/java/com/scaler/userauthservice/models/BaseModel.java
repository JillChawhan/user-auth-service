package com.scaler.userauthservice.models;

import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
public abstract class BaseModel {
    private Long id;
    private Date createdAt;
    private Date updatedAt;
    private Status status;

    public BaseModel() {
        this.createdAt = new Date();
        this.updatedAt = new Date();
        this.status = Status.ACTIVE;
    }
}
