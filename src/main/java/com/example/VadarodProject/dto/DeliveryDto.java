package com.example.VadarodProject.dto;

import com.example.VadarodProject.entity.DeliveryMan;
import com.example.VadarodProject.entity.Review;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@ToString
public class DeliveryDto {
    private Long id;
    @NotBlank(message = "Поле 'Наименование' не заполнено")
    private String name;
    @ToString.Exclude
    private List<DeliveryMan> deliveryManList;
    @ToString.Exclude
    private List<Review> reviews;
}
