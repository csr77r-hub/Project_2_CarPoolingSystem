public abstract class Passenger {

    private String name;
    private String ID;
    private Car carObjectR;
    private double tripCost;

    public Passenger() {

    }

    public Passenger(String name, String ID) {
        this.name = name;
        this.ID = ID;
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    public String getID() {
        return ID;
    }
    public void setID(String ID) {
        this.ID = ID;
    }

    public Car getCarObjectR() {
        return carObjectR;
    }
    public void setCarObjectR(Car carObjectR) {
        this.carObjectR = carObjectR;
    }

    public double getTripCost() {
        return tripCost;
    }
    public void setTripCost(double tripCost) {
        this.tripCost = tripCost;
    }

    public abstract void reservedCar(Car car) throws Exception;

    public void displayInformation() {
        System.out.println("\nName is: " + name +
                "\nID is: " + ID +
                "\nCar Code: " + carObjectR.getCodeCar() +
                "\nRoute Prise: " + carObjectR.getRouteF().getTripPrice() +
                "\nTrip Cost: " + tripCost +
                "\n....................................");
    }
}
