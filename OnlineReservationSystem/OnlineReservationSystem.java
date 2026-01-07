import java.util.*;

class Reservation {
    String name;
    int trainNo;
    String trainName;
    String classType;
    String journeyDate;
    String from;
    String to;
    int pnr;

    Reservation(int pnr, String name, int trainNo, String trainName,
                String classType, String journeyDate, String from, String to) {
        this.pnr = pnr;
        this.name = name;
        this.trainNo = trainNo;
        this.trainName = trainName;
        this.classType = classType;
        this.journeyDate = journeyDate;
        this.from = from;
        this.to = to;
    }

    void display() {
        System.out.println("PNR Number : " + pnr);
        System.out.println("Name       : " + name);
        System.out.println("Train No   : " + trainNo);
        System.out.println("Train Name : " + trainName);
        System.out.println("Class Type : " + classType);
        System.out.println("Date       : " + journeyDate);
        System.out.println("From       : " + from);
        System.out.println("To         : " + to);
    }
}

public class OnlineReservationSystem {

    static Scanner sc = new Scanner(System.in);
    static HashMap<Integer, Reservation> database = new HashMap<>();
    static int pnrCounter = 1001;

    static boolean login() {
        System.out.print("Enter Login ID: ");
        String uid = sc.next();
        System.out.print("Enter Password: ");
        String pwd = sc.next();

        return uid.equals("admin") && pwd.equals("1234");
    }

    static void reserveTicket() {
        sc.nextLine();

        System.out.print("Passenger Name: ");
        String name = sc.nextLine();

        System.out.print("Train Number: ");
        int trainNo = sc.nextInt();
        sc.nextLine();

        String trainName =
                trainNo == 101 ? "Rajdhani Express" :
                trainNo == 102 ? "Shatabdi Express" :
                "Generic Express";

        System.out.print("Class Type: ");
        String classType = sc.nextLine();

        System.out.print("Journey Date: ");
        String date = sc.nextLine();

        System.out.print("From: ");
        String from = sc.nextLine();

        System.out.print("To: ");
        String to = sc.nextLine();

        int pnr = pnrCounter++;
        database.put(pnr, new Reservation(pnr, name, trainNo, trainName,
                classType, date, from, to));

        System.out.println("Reservation Successful. PNR: " + pnr);
    }

    static void cancelTicket() {
        System.out.print("Enter PNR: ");
        int pnr = sc.nextInt();

        if (database.containsKey(pnr)) {
            database.get(pnr).display();
            System.out.print("Confirm Cancellation (Y/N): ");
            char ch = sc.next().charAt(0);

            if (ch == 'Y' || ch == 'y') {
                database.remove(pnr);
                System.out.println("Ticket Cancelled.");
            }
        } else {
            System.out.println("Invalid PNR.");
        }
    }

    public static void main(String[] args) {

        if (!login()) {
            System.out.println("Login Failed!");
            return;
        }

        while (true) {
            System.out.println("\n1. Reserve Ticket");
            System.out.println("2. Cancel Ticket");
            System.out.println("3. Exit");
            System.out.print("Choice: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1 -> reserveTicket();
                case 2 -> cancelTicket();
                case 3 -> System.exit(0);
                default -> System.out.println("Invalid Option");
            }
        }
    }
}
