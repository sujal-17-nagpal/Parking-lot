import java.util.*;

public class ParkingLot {
    
    HashMap<Integer,Car> mp;
    Queue<ParkingSlot> q = new PriorityQueue<>((a,b)->(a.slotNumber-b.slotNumber));
    int size;

    public ParkingLot(int size) {
        this.size = size;
        
        mp = new HashMap<>();
        for(int i = 1;i<=size;i++){
            q.add(new ParkingSlot(i));
        }
    }

    void parkCar(Car c){
       
        if(mp.size() == size){
            System.out.println("Parking full");
            return;
        }
        
        ParkingSlot p = q.poll();
        mp.put((p.slotNumber), c);
        System.out.println("car parked successfully");
    }


    void removeCar(int slotNumber){
        if(!mp.containsKey(slotNumber)){
            System.out.println("No car parked at this slotNumber");
            return;
        }
        mp.remove(slotNumber);
        q.add(new ParkingSlot(slotNumber));
        System.out.println("Car removed at slotNumber : " +slotNumber );
    }

    void printStatus(){
        for(int i =1;i<=size;i++){
            if(mp.containsKey(i)){
                System.out.println("Slot : " +i+" "+ mp.get(i).carNumber);
                
            }
            else {
                System.out.println("Slot :"+i+" "+"is Empty");
            }
        }
    }
}
