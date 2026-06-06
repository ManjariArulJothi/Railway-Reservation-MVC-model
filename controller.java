package controller;

import model.*;
import view.view;

public class controller {

    private view view;

    public controller(view view) {
        this.view = view;
    }

    public void start() {

        boolean loop = true;

        while (loop) {
            int choice = view.menu();

            switch (choice) {

                case 1:
                    Passenger p = view.getPassenger();
                    view.showMessage(TicketBooking.bookTicket(p));
                    break;

                case 2:
                    int id = view.getCancelId();
                    view.showMessage(TicketCancelling.cancelTicket(id));
                    break;

                case 3:
                    view.displayList(TicketBooking.getConfirmed());
                    break;

                case 4:
                    view.displayList(TicketBooking.getRac());
                    break;

                case 5:
                    view.displayList(TicketBooking.getWaiting());
                    break;

                case 6:
                    loop = false;
                    view.showMessage("Thank You");
                    break;
            }
        }
    }
}
