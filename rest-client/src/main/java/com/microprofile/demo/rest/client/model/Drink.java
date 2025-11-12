package com.microprofile.demo.rest.client.model;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
@Getter
@Setter
public class Drink{
    private String name;
    private BigDecimal price;
}