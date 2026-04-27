package main;

import java.util.Scanner;

public class Main {
    private static Rentals rentals = new Rentals();
    private static Scanner kybd = new Scanner(System.in);

    public static void populateVehicles(){
        rentals.addVehicle(new Vehicle("Tesla", "Model 3", "2022", "AA11 AAA", ""));
        rentals.addVehicle(new Vehicle("Nissan", "Leaf", "2021", "BB22 BBB", ""));
        rentals.addVehicle(new Vehicle("BMW", "i4", "2023", "CC33 CCC", ""));
        rentals.addVehicle(new Vehicle("Ford", "Focus", "2019", "DD44 DDD", ""));
        rentals.addVehicle(new Vehicle("Ford", "Escort", "2020", "EE55 EEE", ""));
        rentals.addVehicle(new Vehicle("Volkswagen", "Golf", "2020", "FF66 FFF", ""));
        rentals.addVehicle(new Vehicle("Audi", "A4", "2018", "GG77 GGG", ""));
        rentals.addVehicle(new Vehicle("Yamaha", "R1", "2021", "HH88 HHH", ""));
        rentals.addVehicle(new Vehicle("Harley-Davidson", "Street Glide", "2020", "II99 III", ""));
        rentals.addVehicle(new Vehicle("Kawasaki", "Ninja 650", "2022", "JJ00 JJJ", ""));
        rentals.addVehicle(new Vehicle("Duplicate", "Duplicate", "2022", "AA11 AAA", ""));
    }

    public static void listVehicles(){
        for (Vehicle v : rentals.getVehicles()){
            System.out.println(v.toString());
        }
    }

    public static void listAvailableVehicles(){
        if (rentals.getAvailableVehicles().isEmpty()){
            System.out.println("There are no available vehicles");
        }
        else{
             for (Vehicle v : rentals.getAvailableVehicles()){
                System.out.println(v.toString());
            }
        }
    }

    public static void rentVehicle(){
        Customer customer = new Customer("SMITH80615");
        System.out.println("please Enter the Vehicle registration number");
        String regNum = kybd.nextLine();
        if (rentals.rentVehicle(regNum, customer)){
            System.out.println("Vehicle has been rented");
        }
        else{
            System.out.println("There are no vehicles with that registration number");
        }
    }

    public static void displayMenu(){
        System.out.println("============================================");
        System.out.println("     VEHICLE RENTAL MANAGEMENT SYSTEM       ");
        System.out.println("============================================");
        System.out.println("  [1]  List all vehicles");
        System.out.println("  [2]  List available vehicles by make");
        System.out.println("  [3]  Rent a vehicle");
        System.out.println("  [4]  Return a vehicle");
        System.out.println("  [5]  Calculate rental cost");
        System.out.println("  [6]  List vehicles currently rented by customer");
        System.out.println("  [7]  List vehicles previously rented by customer");
        System.out.println("  [0]  Exit");
        System.out.println("============================================");
        System.out.println("Please enter your choice");
    }

    public static int getUserChoice(){
        int choice = kybd.nextInt();
        kybd.nextLine();
        return choice;
    }

    public static void processChoice(int choice){
        switch(choice){
            case 1:
                listVehicles();
                break;
            case 2:
                listAvailableVehicles();
                break;
            case 3:
                rentVehicle();
                break;
            case 4:
                //returnVehicle();
                break;
            case 5:
                //calculateCost();
                break;
            case 6:
                //listCurrentCustomerVehicles();
                break;
            case 7:
                //listPreviousCustomerVehicles();
                break;
            case 0:
                break;
            default:
                System.out.println("Invalid Choice. Please enter a valid option.");
        }
    }
    public static void main(String[] args) throws Exception {
        int choice;
        populateVehicles();
        do{
            displayMenu();
            choice = getUserChoice();
            processChoice(choice);
        } while(choice != 0);
    }
}
