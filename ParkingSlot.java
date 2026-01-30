public class ParkingSlot {
    int slotNumber;
    Car parkedCar;

    public ParkingSlot(int number) {
        slotNumber = number;
    }

    boolean isEmpty(){
        return (parkedCar == null);
    }

    void parkCar(Car c){
        parkedCar = c;
    }

    
}
