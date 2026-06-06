package model;

import java.util.*;

public class TicketBooking {

    protected static int berthLimit = 6 / 3;
    protected static int racLimit = 1;
    protected static int waitingListLimit = 1;

    protected static int upperSeatNumber = 1;
    protected static int middleSeatNumber = 2;
    protected static int lowerSeatNumber = 3;

    protected static ArrayList<Passenger> confirmedList = new ArrayList<>();
    protected static ArrayList<Passenger> upperList = new ArrayList<>();
    protected static ArrayList<Passenger> middleList = new ArrayList<>();
    protected static ArrayList<Passenger> lowerList = new ArrayList<>();

    protected static Queue<Passenger> racQueue = new LinkedList<>();
    protected static Queue<Passenger> waitingQueue = new LinkedList<>();

    public static String bookTicket(Passenger p) {

        if (upperList.size() == berthLimit &&
            middleList.size() == berthLimit &&
            lowerList.size() == berthLimit) {

            if (racQueue.size() < racLimit) {
                p.setTicketType("rac");
                racQueue.add(p);
                return "Added to RAC | ID: " + p.getId();
            }
            if (waitingQueue.size() < waitingListLimit) {
                p.setTicketType("waiting");
                waitingQueue.add(p);
                return "Added to Waiting List | ID: " + p.getId();
            }
            return "No tickets available";
        }

        assignSeat(p);
        confirmedList.add(p);
        return "Booking Confirmed | ID: " + p.getId();
    }

    private static void assignSeat(Passenger p) {

        p.setTicketType("berth");

        if (p.getPrefer() == 'U') {
            p.setSeatNumber(upperSeatNumber);
            upperSeatNumber += 3;
            upperList.add(p);
        } else if (p.getPrefer() == 'M') {
            p.setSeatNumber(middleSeatNumber);
            middleSeatNumber += 3;
            middleList.add(p);
        } else {
            p.setSeatNumber(lowerSeatNumber);
            lowerSeatNumber += 3;
            lowerList.add(p);
        }
    }

    public static List<Passenger> getConfirmed() { return confirmedList; }
    public static Queue<Passenger> getRac() { return racQueue; }
    public static Queue<Passenger> getWaiting() { return waitingQueue; }
}
