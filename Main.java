public class Main {
    public static void main(String[] args) {
        ParkingLot lot = new ParkingLot(10);
        lot.parkCar(new Car("HR-01"));
        lot.parkCar(new Car("HR-02"));
        lot.removeCar(1);
        lot.printStatus();
    }
}
