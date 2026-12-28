public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] vehicles = {
            new Vehicle("GT-2995-09", 20, 10.0),
            new Trotro("FA-3361-12", 12, 2.0, "Legon - Achimota"),
            new Taxi("GT- 7639-15", 5.0, true),
            new IntercityBus("GR-5928", 45, 25.0, "STC"),
            new VipBus("GT-55545", 30, 20.0, "STC", true)
      
        };

        double km = 20;

        for (Vehicle v : vehicles) {
            System.out.println(v.getDetails());
            System.out.println("Fare for " + km + "km: GHS" + String.format("%.2f", v.calculateFare(km)));
            System.out.println();
        }
    } 
}
