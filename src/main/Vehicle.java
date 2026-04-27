package main;

public class Vehicle {
    private String make;
    private String model;
    private String regYear;
    private String regNum;
    private String licenseNum;

    public Vehicle(String make, String model, String regYear, String regNum, String licenseNum) {
        this.make = make;
        this.model = model;
        this.regYear = regYear;
        this.regNum = regNum;
        this.licenseNum = licenseNum;
    }

    public String getMake() {
        return this.make;
    }

    public void setMake(String make) {
        this.make = make;
    }

    public String getModel() {
        return this.model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public String getRegistrationYear() {
        return this.regYear;
    }
    public void setRegistrationYear(String registrationYear) {
        this.regYear = registrationYear;
    }

    public String getRegNum() {
        return this.regNum;
    }

    public void setRegNum(String regNum) {
        this.regNum = regNum;
    }

    public String getLicenseNum() {
        return this.licenseNum;
    }

    public void setLicenseNum(String licenseNum) {
        this.licenseNum = licenseNum;
    }

    @Override
    public String toString(){
        return "Publication [make=" + make + ", model=" + model + ",  registration year=" + regYear
        + ", registration number=" + regNum+  ", license number=" + licenseNum + "]";
    }
    
}
