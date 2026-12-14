//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {

    Scanner input = new Scanner(System.in);

    System.out.println("\n** Welcome to Car Pooling System **");

    System.out.println("\nPlease enter: start pickUp Address then destination address: ");
    Route route1 = new Route(input.nextLine(), input.nextLine(), 300);

    System.out.println("\nPlease enter: start pickUp Address then destination address: ");
    Route route2 = new Route(input.nextLine(), input.nextLine(), 700);

    Car car1 = new Car("100", route1, 4);
    Car car2 = new Car("101", route2, 0);

    Passenger[] passengers = new Passenger[2];

    passengers[0] = new Subscribers("Rimas", "200");
    passengers[1] = new Non_Subscribers("Lujain", "201", true);

    try {

        passengers[0].reservedCar(car1);
        passengers[0].displayInformation();

        passengers[1].reservedCar(car2);
        passengers[1].displayInformation();

    } catch (Exception e) {
        System.out.print(e.getMessage());
        System.out.println("\n............................................................");
    }
}
