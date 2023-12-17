package edu.bbte.idde.keim2152.spring.model.dto.incoming;

import jakarta.validation.constraints.NotEmpty;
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

    @NotEmpty
    @Positive
    private Float price;
    
    @NotEmpty
    @Positive
    private Integer mileage;
    
    @NotEmpty
    @Size(min = 1800, max = 2030)
    private Integer yearOfManufacture;
    
    @NotEmpty
    @Size(min = 5, max = 12)
    private String phoneNumber;
}
