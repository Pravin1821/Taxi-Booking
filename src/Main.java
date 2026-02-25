import model.Customer;
import model.Taxi;
import service.CustomerService;

import java.util.*;
public class Main{
    static Scanner scan = new Scanner(System.in);
    static CustomerService service = new CustomerService();
    public static void main(String [] args){
        System.out.println("Enter total number of taxis");
        int n = scan.nextInt();
        service.addTaxi(n);
        while(true){
            System.out.println("Taxi Booking Application");
            System.out.println("1. Book Taxi");
            System.out.println("2. View Taxis");
            System.out.println("3. Exit");
            int choice = scan.nextInt();
            switch (choice){
                case 1 -> {
                    System.out.println("Enter Customer ID: ");
                    int id = scan.nextInt(); scan.nextLine();
                    System.out.println("Enter Picup Location: ");
                    String picUp = scan.nextLine();
                    System.out.println("Enter Drop Location: ");
                    String drop = scan.nextLine();
                    System.out.println("Enter picUp Time");
                    int time = scan.nextInt();
                    Customer customer = new Customer(id,picUp,drop,time);
                    service.bookTaxi(customer);
                }
                case 2 -> {
                    System.out.println("Taxis: ");
                    service.viewAllTaxi();
                }
                case 3 -> System.exit(0);
                default -> System.out.println("No option available");
            }
        }
    }
}