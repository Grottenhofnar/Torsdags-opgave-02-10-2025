package Task_1;

//1.a
public class Customer {
    private String firstName;
    private String lastName;
    private String username;
    private int id;
    private static int counter;
    //1.b
    public Customer(String firstName, String lastName, String username){
        this.firstName = firstName;
        this.lastName = lastName;
        this.username = username;
        //1.c
        counter++;
        this.id = counter;
    }
    public String getFirstName() {
        return firstName;
    }
    public String getLastName() {
        return lastName;
    }
    public String getUsername() {
        return username;
    }
    public int getId() {
        return id;
    }
    //1.d
    public String toString(){
        String s = "Full name: " + firstName + " " + lastName + " - Username: " + username;
        return s;
    }



}
