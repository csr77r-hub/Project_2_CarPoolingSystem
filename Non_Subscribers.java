public class Non_Subscribers extends Passenger {

    private boolean discount;

    public Non_Subscribers() {

    }

    public Non_Subscribers(String name, String ID, boolean discount) {
        super(name, ID);
        this.discount = discount;
    }

    public boolean isDiscount() {
        return discount;
    }
    public void setDiscount(boolean discount) {
        this.discount = discount;
    }

    @Override
    public void reservedCar(Car car) throws Exception {
        if (car.getMaximumCapacity() == 0) {
            throw new Exception("Car is full.");
        }
        setCarObjectR(car);
        if (discount) {
            setTripCost(car.getRouteF().getTripPrice() - (car.getRouteF().getTripPrice() * 0.10));
        } else {
            setTripCost(car.getRouteF().getTripPrice());
        }
    }

    @Override
    public void displayInformation() {
        System.out.println("\n............................................................");
        System.out.print("Non_Subscribers");
        super.displayInformation();
        System.out.println("Discount is: " + discount
                +"\n....................................");
    }
}
