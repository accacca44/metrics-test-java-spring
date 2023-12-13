package edu.bbte.idde.keim2152.backend.dto;

import lombok.Data;

@Data
public class IncomingCarDto {
    private String make;
    private String model;
    private Float price;
    private Integer mileage;
    private Integer yearOfManufacture;
    private String phoneNumber;
    private Long userId;
}
