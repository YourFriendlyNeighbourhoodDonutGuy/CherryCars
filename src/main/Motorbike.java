package main;

public class Motorbike extends Vehicle {
    boolean sidecar;

    public Motorbike(String make, String model, String regYear, String regNum, String licenseNum, boolean sidecar) {
        super(make, model, regYear, regNum, licenseNum);
        this.sidecar = sidecar;
    }

    public boolean isSidecar() {
        return sidecar;
    }
    
    
    
}
