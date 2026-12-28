public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = {
            new Employee("Stephanie Yaa", "SY2295", 5000.0),
            new HourlyEmployee("Kojo Antwi", "KA95" , 50.0, 10),
            new CommissionEmployee("Stella Edinburgh", "SE2395", 4500, 20000, 0.25),
            new Intern("Lydia Sackey", "LY9582")                        
        };

        System.out.println("STAFF");
        for (Employee e : staff) {
            System.out.println(e);
        }

        System.out.println();
        System.out.println(" Descriptions");
        for (Employee e : staff) {
            System.out.println(Payroll.describe(e));
        }

        System.out.println();
        System.out.println("Bonuses");
        for (Employee e : staff) {
            System.out.println(e.getName() + ": 10% bonus = GHS "
                    + String.format("%.2f", Payroll.calculateBonus(e))
                    + ", 15% bonus = GHS "
                    + String.format("%.2f", Payroll.calculateBonus(e, 15)));
        }

        System.out.println();
        System.out.println("Total payroll: GHS " + String.format("%.2f", Payroll.totalPayroll(staff))); 
    }
    
}
