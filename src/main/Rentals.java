package main;
import java.util.ArrayList;

public class Rentals {
    private ArrayList<Vehicle> vehicles;

    public Rentals(){
        vehicles = new ArrayList<>();
    }

    public void addVehicle(Vehicle vehicle){
        vehicles.add(vehicle);
    }

    public ArrayList<Vehicle> getVehicles(){
        return vehicles;
    }

    public ArrayList<Vehicle> getAvailableVehicles(){
        ArrayList<Vehicle> available = new ArrayList<>();
        for(Vehicle v : vehicles){
            if(v.getLicenseNum().isEmpty()){
                available.add(v);
            }
        }
        return available;
    }

    public ArrayList<Vehicle> getAvailableMake(String make){
        ArrayList<Vehicle> available = new ArrayList<>();

        for (Vehicle v: vehicles){
            if (v.getMake() == make && v.getLicenseNum().isEmpty()){
                available.add(v);
            }
        }

        return available;
    }

    public boolean rentVehicle(String reg, Customer customer){
        for (Vehicle v : vehicles){
            if (v.getRegNum().equalsIgnoreCase(reg) && v.getLicenseNum().isEmpty()){
                customer.addCurrentRental(v);
                v.setLicenseNum(customer.getLicenseNum());
                return true;
            }
        }
        return false;
    }

    public void returnVehicle(String reg, Customer customer){
        for (Vehicle v : vehicles){
            if (v.getRegNum() == reg && v.getLicenseNum().isEmpty()){
                customer.addPreviousRental(v);
                v.setLicenseNum("");
            }
        }
    }
    

    
}
