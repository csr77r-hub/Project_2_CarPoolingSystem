public class Subscribers extends Passenger {

    public Subscribers(String name, String ID) {
        super(name, ID);
    }

    @Override
    public void reservedCar(Car car) throws Exception {
        if (car.getMaximumCapacity() == 0) {
            throw new Exception("Car is full.");
        }
        setCarObjectR(car);
        setTripCost(car.getRouteF().getTripPrice() - (car.getRouteF().getTripPrice() * 0.50));
    }

    @Override
    public void displayInformation() {
        System.out.println("\n............................................................");
        System.out.print("Subscribers ");
        super.displayInformation();
    }
}
