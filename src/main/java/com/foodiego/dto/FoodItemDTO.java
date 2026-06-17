package com.foodiego.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class FoodItemDTO {
    private Integer itemId;
    private String name;
    private String category;
    private String description;
    private Double price;
    private Boolean isAvailable;
}
