public class IntercityBus extends Vehicle {
    private String company;

    public IntercityBus(String registationNumber, int capacity, double baseFare, String company) {
        super(registationNumber, capacity, baseFare);
        this.company = company;
    }

    public String getCompany() {
        return company;
    }

    @Override
    public String getDetails() {
        return super.getDetails() + " | Company: " + company;
    }
    
}
