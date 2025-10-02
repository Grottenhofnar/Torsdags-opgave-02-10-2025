package Task_2;

//2.b
public class Main {
    public static void main(String[] args) {

        //2.g
        Cafe newCafe = new Cafe();
        newCafe.loadMenuData();
        //2.h
        System.out.println("Coffee menu: ");
        for(String coffee : newCafe.getCoffeeMenu()){
            System.out.println("- " + coffee);
        }
    }
}
