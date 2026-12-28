public class Payroll { 
    // Total pay of everthing 
    public static double totalPayroll(Employee[] staff) {
        double total = 0.0;
        for (Employee e : staff) {
            total += e.calculatePay();
        }
        return total;
    }

    // Overload bonus menthods
    public static double calculateBonus(Employee e) {
        return calculateBonus(e, 10.0);
    }

    public static double calculateBonus(Employee e, double percent) {
        return e.calculatePay() * percent / 100.0;
    }

    // Describing (Employee e) using pattern matching with instance of 
    public static String describe(Employee e) {
        if (e instanceof HourlyEmployee h) {
            return h.getName() + " Worked " + h.getHoursWorked() + " hours";

        } else if (e instanceof CommissionEmployee c) {
            return c.getName() + " Sold GHC " + String.format("%.2f", c.getSalesTotal());

        } else {
            return e.getName() + " its a fixed amount.";
        }
    } 
}
