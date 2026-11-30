package net.tayebi.orderservice.query.enums;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.*;


public enum OrderStatus {
    CREATED, ACTIVATED, ABANDONED, IN_PREPARATION, SHIPPED, DELIVERED
}