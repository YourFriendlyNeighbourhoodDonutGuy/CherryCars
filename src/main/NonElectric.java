package main;

public class NonElectric extends Car{
    String fuelType;

    public NonElectric(String make, String model, String regYear, String regNum, String licenseNum, int doorsNum,
            String fuelType) {
        super(make, model, regYear, regNum, licenseNum, doorsNum);
        this.fuelType = fuelType;
    }

    public String getFuelType() {
        return this.fuelType;
    }

    
        
}
