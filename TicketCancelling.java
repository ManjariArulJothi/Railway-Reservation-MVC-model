package model;

public class TicketCancelling extends TicketBooking {

    public static String cancelTicket(int id) {

        for (Passenger p : confirmedList) {
            if (p.getId() == id) {
                confirmedList.remove(p);
                moveRacToConfirmed();
                return "Cancelled Successfully";
            }
        }

        for (Passenger p : racQueue) {
            if (p.getId() == id) {
                racQueue.remove(p);
                moveWaitingToRac();
                return "Cancelled Successfully";
            }
        }

        for (Passenger p : waitingQueue) {
            if (p.getId() == id) {
                waitingQueue.remove(p);
                return "Cancelled Successfully";
            }
        }

        return "Invalid ID";
    }

    private static void moveRacToConfirmed() {
        Passenger p = racQueue.poll();
        if (p != null) {
            confirmedList.add(p);
        }
        moveWaitingToRac();
    }

    private static void moveWaitingToRac() {
        Passenger p = waitingQueue.poll();
        if (p != null) {
            racQueue.add(p);
        }
    }
}
