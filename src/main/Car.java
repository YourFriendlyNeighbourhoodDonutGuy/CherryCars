package main;

public class Car extends Vehicle{
    private int doorsNum;

    public Car(String make, String model, String regYear, String regNum, String licenseNum, int doorsNum){
        super(make, model, regYear, regNum, licenseNum);
        this.doorsNum = doorsNum;

    }

    public int getDoorsNum() {
        return this.doorsNum;
    }

    
}