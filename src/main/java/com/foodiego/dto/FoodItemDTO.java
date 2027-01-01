package com.foodiego.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class FoodItemDTO {
    private Integer itemId;
    private String name;
    private String category;
    private String description;
    private BigDecimal price;
    private Boolean isAvailable;
}
