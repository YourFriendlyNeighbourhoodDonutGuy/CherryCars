package main;

public class Electric extends Car{
    int milesPerCharge;
    public Electric(String make, String model, String regYear, String regNum, String licenseNum, int doorsNum, int milesPerCharge){
        super(make, model, regYear, regNum, licenseNum, doorsNum);
        this.milesPerCharge = milesPerCharge;
    }

    public int getMilesPerCharge(){
        return this.milesPerCharge;
    }
}
