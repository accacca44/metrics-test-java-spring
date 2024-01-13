package edu.bbte.idde.keim2152.spring.model.dto.incoming;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class CarListingIncomingDto {
    @NotEmpty
    @Size(min = 1, max = 32)
    private String make;
    
    @NotEmpty
    @Size(min = 1, max = 32)
    private String model;

    @NotNull
    @Positive
    private Float price;
    
    @NotNull
    @Positive
    private Integer mileage;
    
    @NotNull
    private Integer yearOfManufacture;
    
    @NotEmpty
    private String phoneNumber;

    @NotEmpty
    private Long userId;
}
