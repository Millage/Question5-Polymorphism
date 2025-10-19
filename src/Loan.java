public abstract class Loan {
    // Data members
    private int loan_id;
    private double amount;
    private String cust_name;

    // Default no-arg constructor initializing amount to 0
    public Loan() {
        this.amount = 0.0;
    }

    // Set methods for loan_id and cust_name
    public void setLoan_id(int loan_id) {
        this.loan_id = loan_id;
    }

    public void setCust_name(String cust_name) {
        this.cust_name = cust_name;
    }

    // Get methods for loan_id and cust_name
    public int getLoan_id() {
        return loan_id;
    }

    public String getCust_name() {
        return cust_name;
    }

    // Method to set loan amount
    public void setAmount(double amount) {
        this.amount = amount;
    }

    // Method to return loan amount
    public double getAmount() {
        return amount;
    }

    // Abstract method to indicate loan type
    public abstract String getLoanType();
}