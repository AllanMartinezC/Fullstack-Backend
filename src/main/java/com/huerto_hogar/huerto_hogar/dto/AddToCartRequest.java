package com.huerto_hogar.huerto_hogar.dto;

import lombok.Data;

@Data
public class AddToCartRequest {
    private Long productoId;
    private Integer cantidad;
}