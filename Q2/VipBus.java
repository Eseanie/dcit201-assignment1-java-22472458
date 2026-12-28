
public class VipBus extends IntercityBus {
    private boolean hasWifi;

    public VipBus(String RegistrationNumber, int capacity, double baseFare, String company, boolean hasWifi) {
        super(RegistrationNumber, capacity, baseFare, company);
        this.hasWifi = hasWifi;
    }

    public boolean hasWifi() {
        return hasWifi;
    }

    @Override
    public double calculateFare(double km) {
        return super.calculateFare(km) * 1.5;
    }

    @Override
    public String getDetails() {
        String wifi = hasWifi ? "yes" : "no";
        return super.getDetails() + "WiFi:" + wifi;
    }

}
