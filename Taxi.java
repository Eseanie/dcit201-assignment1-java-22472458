public class Taxi extends Vehicle {
    private boolean airConditioned;

    //Constructor
    public Taxi(String registrationNumber, double baseFare, boolean airConditioned) {
        super(registrationNumber, 4, baseFare);
        this.airConditioned = airConditioned;
    }

    public boolean isAirConditioned() {
        return airConditioned;
    }

   
    @Override
    public double calculateFare(double km) {
        double fare = super.calculateFare(km);
        if (airConditioned) {
            fare = fare * 1.20;

        }
        return fare;
    }

    @Override
    public String getDetails() {
       String airCondition = airConditioned ? "yes" : "no";
        return super.getDetails() + " A/C: " + airCondition;
    }

}