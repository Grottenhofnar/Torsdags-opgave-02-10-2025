package Task_3;

import java.util.ArrayList;

public class Main {
    //3.g
    public static void main(String[] args) {
        //3.g
        Room room1 = new Room(5, 12);
        Room room2 = new Room(12, 6);
        Room room3 = new Room(2, 22);
        //3.h
        ArrayList<Room> roomCollection = new ArrayList<>();
        roomCollection.add(room1);
        roomCollection.add(room2);
        roomCollection.add(room3);
        //3.i
        Building building = new Building(roomCollection,4);

        int totalLamps = countLampsInBuilding(building);
        System.out.println("Total Number of Lamps: " + totalLamps);

        int totalWindows = countWindowsInBuilding(building);
        System.out.println("Total Number of Windows: " + totalWindows);

        int totalRooms = countRoomsInBuilding(building);
        System.out.println("Total Number of Rooms: " + totalRooms);

        boolean isTrue = isNormal(building);
        System.out.println(isNormal(building));
    }
    //3.j
    private static int countRoomsInBuilding(Building building) {
        int total = 0;
        ArrayList<Room> rooms = building.getRooms();

        for (int i = 0; i < rooms.size(); i++) {
            Room room = rooms.get(i);
            total += rooms.size();
        }
        return total;
    }
    //3.j
    private static int countWindowsInBuilding(Building building){
        int total = 0;
        ArrayList<Room> rooms = building.getRooms();

        for(int i = 0; i < rooms.size(); i++){
            Room room = rooms.get(i);
            total += room.getNumberOfWindows();
        }
        return total;
    }
    //3.j
    private static int countLampsInBuilding(Building building){
        int total = 0;
        ArrayList<Room> rooms = building.getRooms();

        for(int i = 0; i < rooms.size(); i++){
            Room room = rooms.get(i);
            total += room.getNumberOfLamps();
        }
        return total;
    }
    //3.k
    private static boolean isNormal(Building building){
        if(building.getRooms().size() <= building.getNumberOfFloors()){
            return true;
        }else{
            return false;
        }

    }
}
