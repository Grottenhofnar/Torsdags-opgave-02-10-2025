package Task_3;

public class Room {

    //3.a
    private int numberOfLamps;
    private int numberOfWindows;

    //3.b
    public Room(int numberOfLamps, int numberOfWindows) {
        this.numberOfLamps = numberOfLamps;
        this.numberOfWindows = numberOfWindows;
    }
    //3.c
    public int getNumberOfLamps() {
        return numberOfLamps;
    }
    //3.c
    public void setNumberOfLamps(int numberOfLamps) {
        this.numberOfLamps = numberOfLamps;
    }
    //3.c
    public int getNumberOfWindows() {
        return numberOfWindows;
    }
    //3.c
    public void setNumberOfWindows(int numberOfWindows) {
        this.numberOfWindows = numberOfWindows;
    }

}
