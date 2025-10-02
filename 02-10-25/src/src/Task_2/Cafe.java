package Task_2;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

//2.c
public class Cafe {
    private ArrayList<String> coffeeMenu;

    public Cafe() {
        coffeeMenu = new ArrayList<>();

    }
    //2.c
    public ArrayList<String> getCoffeeMenu(){
        return coffeeMenu;
    }
    //2.c, 2.d, 2.e
    public void loadMenuData(){
        try {
            File file = new File("coffees.txt");
            Scanner scanner = new Scanner(file);

            while (scanner.hasNextLine()){
                String coffeeName = scanner.nextLine().trim();
                if (!coffeeName.isEmpty()) {
                    coffeeMenu.add(coffeeName);
                }
            }
            scanner.close();
        } catch(FileNotFoundException e){
            System.out.println("File not found. Check path and filename");
        }
    }
}
