public class Car {

    private String codeCar;
    private Route routeF;
    private int maximumCapacity;

    public Car() {

    }

    public Car(String codeCar, Route routeF, int maximumCapacity) {
        this.codeCar = codeCar;
        this.routeF = routeF;
        this.maximumCapacity = maximumCapacity;
    }

    public String getCodeCar() {
        return codeCar;
    }
    public void setCodeCar(String codeCar) {
        this.codeCar = codeCar;
    }

    public Route getRouteF() {
        return routeF;
    }
    public void setRouteF(Route routeF) {
        this.routeF = routeF;
    }

    public int getMaximumCapacity() {
        return maximumCapacity;
    }
    public void setMaximumCapacity(int maximumCapacity) {
        this.maximumCapacity = maximumCapacity;
    }
}
