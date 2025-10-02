package Task_1;
import java.util.ArrayList;

public class Main {
    //1.e
    public static void main(String[] args){

        ArrayList<Customer> customers = new ArrayList<>();

        customers.add(new Customer("Jens", "Hansen", "MegaKnight"));
        customers.add(new Customer("Jesper", "Lund", "Nødderne"));
        customers.add(new Customer("Benny", "Joakim", "Anden"));

        printCustomers(customers);


    }
    //1.f
    static void printCustomers(ArrayList customers){
        for(Object customer:customers){
            System.out.println(customer);
        }
    }
}
