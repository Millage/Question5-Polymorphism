public class Main {
    void main() {
        // Create CarLoan objects
        CarLoan loan1 = new CarLoan();
        CarLoan loan2 = new CarLoan();

        loan1.setLoan_id(1001);
        loan1.setCust_name("John Doe");
        loan1.setAmount(50000.0);
        loan1.setCar_lien(10000.0);

        loan2.setLoan_id(1002);
        loan2.setCust_name("Jane Smith");
        loan2.setAmount(75000.0);
        loan2.setCar_lien(15000.0);

        // Display all values
        IO.println("Loan 1 Details:");
        IO.println("ID: " + loan1.getLoan_id());
        IO.println("Type: " + loan1.getLoanType());
        IO.println("Amount: " + loan1.getAmount());
        IO.println("Customer Name: " + loan1.getCust_name());
        IO.println("Car Lien: " + loan1.getCar_lien());

        IO.println("\nLoan 2 Details:");
        IO.println("ID: " + loan2.getLoan_id());
        IO.println("Type: " + loan2.getLoanType());
        IO.println("Amount: " + loan2.getAmount());
        IO.println("Customer Name: " + loan2.getCust_name());
        IO.println("Car Lien: " + loan2.getCar_lien());
    }
}