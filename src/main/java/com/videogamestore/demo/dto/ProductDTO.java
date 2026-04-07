package com.videogamestore.demo.dto;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.*;

@AllArgsConstructor @NoArgsConstructor
@Getter @Setter
@Builder
public class ProductDTO {
    private Long id_prod;
    @NotBlank(message = "Name is required")
    private String name;
    @NotNull (message = "Brand have not been empty")
    private String brand;
    @NotNull(message = "Cost have not been empty")
    private Double cost;
    @NotNull (message = "Available quantity have not been empty")
    @Positive(message = "Available quantity must be greater than 0")
    private int availableQuantity;

}
