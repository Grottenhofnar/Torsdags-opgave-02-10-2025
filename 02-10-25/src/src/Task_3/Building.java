package Task_3;
import java.util.ArrayList;


public class Building {
    //3.d
    private ArrayList<Room> rooms;
    private int NumberOfFloors;


    //3.e
    public Building(ArrayList<Room> rooms, int numberOfFloors) {
        this.rooms = rooms;
        this.NumberOfFloors = numberOfFloors;
    }
    //3.f
    public ArrayList<Room> getRooms() {
        return rooms;
    }
    //3.f
    public int getNumberOfFloors() {
        return NumberOfFloors;
    }
    //3.f
    public void setNumberOfFloors(int numberOfFloors) {
        this.NumberOfFloors = numberOfFloors;
    }

}
