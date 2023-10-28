package edu.bbte.idde.keim2152.backend.model;

public class CarListing extends BaseEntity {
    private String make;
    private String model;
    private Float price;
    private Integer mileage;
    private Integer yearOfManufacture;
    private String phoneNumber;

    public CarListing(String make, String model, float price, int mileage, int yearOfManufacture, String phoneNumber) {
        super();
        this.make = make;
        this.model = model;
        this.price = price;
        this.mileage = mileage;
        this.yearOfManufacture = yearOfManufacture;
        this.phoneNumber = phoneNumber;
    }

    public String getMake() {
        return make;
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

    public float getPrice() {
        return price;
    }

    public void setPrice(float price) {
        this.price = price;
    }

    public int getMileage() {
        return mileage;
    }

    public void setMileage(int mileage) {
        this.mileage = mileage;
    }

    public int getYearOfManufacture() {
        return yearOfManufacture;
    }

    public void setYearOfManufacture(int yearOfManufacture) {
        this.yearOfManufacture = yearOfManufacture;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    @Override
    public String toString() {
        return "CarListing{" +
                "id='" + getId() + '\'' +
                "make='" + make + '\'' +
                ", model='" + model + '\'' +
                ", price=" + price +
                ", mileage=" + mileage +
                ", yearOfManufacture=" + yearOfManufacture +
                ", phoneNumber='" + phoneNumber;
    }
}
