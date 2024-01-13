package edu.bbte.idde.keim2152.spring.model.dto.outgoing;

import lombok.Data;

@Data
public class CarListingDetailedDto {
    private Long id;
    private String make;
    private String model;
    private Float price;
    private Integer mileage;
    private Integer yearOfManufacture;
    private String phoneNumber;
    private UserReducedDto user;
}
