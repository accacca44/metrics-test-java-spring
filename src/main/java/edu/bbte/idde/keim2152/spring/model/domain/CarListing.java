package edu.bbte.idde.keim2152.spring.model.domain;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Data
@EqualsAndHashCode(callSuper = true)
@Entity
@Table(name = "carlistings")
@NoArgsConstructor
@AllArgsConstructor
public class CarListing extends BaseEntity {
    private String make;
    private String model;
    private Float price;
    private Integer mileage;
    private Integer yearOfManufacture;
    private String phoneNumber;

    @JsonIgnore
    @ManyToOne(fetch = FetchType.EAGER, cascade = {CascadeType.PERSIST, CascadeType.MERGE})
    private User user;

    @Override
    public String toString() {
        return "CarListing{"
                + "id=" + id + '\''
                + "make='" + make + '\''
                + ", model='" + model + '\''
                + ", price=" + price
                + ", mileage=" + mileage
                + ", yearOfManufacture="
                + yearOfManufacture + ", phoneNumber='" + phoneNumber + '\''
                + ", userId="
                + user.getId();
    }
}