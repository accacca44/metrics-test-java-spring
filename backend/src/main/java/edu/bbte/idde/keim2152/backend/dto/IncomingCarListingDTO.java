package edu.bbte.idde.keim2152.backend.dto;

public class IncomingCarListingDTO {
    private String make;
    private String model;
    private Float price;
    private Integer mileage;
    private Integer yearOfManufacture;
    private String phoneNumber;

    public String getMake() {
        return make;
    }

    @Override
    public String toString() {
        return new StringBuilder()
                .append("CarListingDTO{")
                .append("make='")
                .append(make)
                .append('\'')
                .append(", model='")
                .append(model)
                .append('\'')
                .append(", price=")
                .append(price)
                .append(", mileage=")
                .append(mileage)
                .append(", yearOfManufacture=")
                .append(yearOfManufacture)
                .append(", phoneNumber='")
                .append(phoneNumber)
                .append('\'')
                .append('}')
                .toString();
    }

    public void setMake(String make) {
        this.make = make;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public Float getPrice() {
        return price;
    }

    public void setPrice(Float price) {
        this.price = price;
    }

    public Integer getMileage() {
        return mileage;
    }

    public void setMileage(Integer mileage) {
        this.mileage = mileage;
    }

    public Integer getYearOfManufacture() {
        return yearOfManufacture;
    }

    public void setYearOfManufacture(Integer yearOfManufacture) {
        this.yearOfManufacture = yearOfManufacture;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

}
