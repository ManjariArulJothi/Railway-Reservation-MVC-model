package view;

import java.util.Scanner;
import model.Passenger;

public class view {

    private Scanner sc = new Scanner(System.in);

    public int menu() {
        System.out.println("\n1.Book 2.Cancel 3.Display 4.RAC 5.Wait 6.Exit");
        return sc.nextInt();
    }

    public Passenger getPassenger() {
        System.out.println("Name:");
        String name = sc.next();
        System.out.println("Age:");
        int age = sc.nextInt();
        System.out.println("Preference (U/M/L):");
        char pref = sc.next().charAt(0);
        return new Passenger(name, age, pref);
    }

    public int getCancelId() {
        System.out.println("Enter Ticket ID:");
        return sc.nextInt();
    }

    public void showMessage(String msg) {
        System.out.println(msg);
    }

    public void displayList(Iterable<?> list) {
        for (Object o : list)
            System.out.println(o);
    }
}
