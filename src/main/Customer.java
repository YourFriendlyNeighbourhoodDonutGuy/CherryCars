package main;

import java.util.ArrayList;

public class Customer{
    private String licenseNum;
    private ArrayList<Vehicle> previousRentals;
    private ArrayList<Vehicle> currentRentals;

    public Customer(String licenseNum){
        this.licenseNum = licenseNum;
        this.previousRentals = new ArrayList<>();
        this.currentRentals = new ArrayList<>();
    }

    public String getLicenseNum() {
        return this.licenseNum;
    }
    public void setLicenseNum(String licenseNum) {
        this.licenseNum = licenseNum;
    }

    public void addCurrentRental(Vehicle vehicle){
        currentRentals.add(vehicle);
    }

    public void addPreviousRental(Vehicle vehicle){
        for (Vehicle v : currentRentals){
            if (v == vehicle){
                currentRentals.remove(vehicle);
                break;
            }
        }
        previousRentals.add(vehicle);
    }

    public ArrayList<Vehicle> getPreviousRentals() {
        return previousRentals;
    }

    public ArrayList<Vehicle> getCurrentRentals() {
        return currentRentals;
    }


    
}
