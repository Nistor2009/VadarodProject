package com.example.VadarodProject.dto;

import com.example.VadarodProject.entity.Client;
import com.example.VadarodProject.entity.Price;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@ToString
public class OrderDto {
    private Long id;
    private int state;
    @ToString.Exclude
    private List<Price> priceList;
    @NotNull(message = "Поле 'Клиент' не заполнено")
    @ToString.Exclude
    private Client client;
}
