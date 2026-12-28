public class Employee {
    private String name;
    private String staffID;
    private double monthlySalary;

    public Employee(String name, String staffID, double monthlySalary) {
        this.name = name;
        this.staffID = staffID; 
        this.monthlySalary = monthlySalary;

    }

    public String getName() {
        return name;
    }

    public String getstaffID() {
        return staffID;
    }

    public String getRole() {
        return "Salaried";
    }

    public double calculatePay() {
        return monthlySalary;
    }

    @Override
    public String toString() {
        return staffID + "  " + name + "  " + getRole() + "GHS " + String.format("%.2f", calculatePay());

    }
}
