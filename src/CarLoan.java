public class CarLoan extends Loan {
    // Variable for car_lien
    private double car_lien;

    // No-arg constructor initializing amount, loan_id, and cust_name
    public CarLoan() {
        super(); // Calls parent's constructor to set amount to 0
        setLoan_id(0); // Initialize loan_id to 0
        setCust_name("Unknown"); // Initialize cust_name
    }

    // Method to assign value to lien
    public void setCar_lien(double car_lien) {
        this.car_lien = car_lien;
    }

    // Method to return value of lien
    public double getCar_lien() {
        return car_lien;
    }

    // Implementing the abstract method
    @Override
    public String getLoanType() {
        return "Car Loan";
    }
}