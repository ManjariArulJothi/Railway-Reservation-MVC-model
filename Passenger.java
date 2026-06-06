package model;

public class Passenger {

    private static int idProvider = 0;
    private int id;
    private String name;
    private int age;
    private char prefer;
    private String ticketType;
    private int seatNumber;

    public Passenger(String name, int age, char prefer) {
        this.id = ++idProvider;
        this.name = name;
        this.age = age;
        this.prefer = prefer;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public int getAge() { return age; }
    public char getPrefer() { return prefer; }
    public String getTicketType() { return ticketType; }
    public int getSeatNumber() { return seatNumber; }

    public void setPrefer(char prefer) { this.prefer = prefer; }
    public void setTicketType(String ticketType) { this.ticketType = ticketType; }
    public void setSeatNumber(int seatNumber) { this.seatNumber = seatNumber; }

    @Override
    public String toString() {
        return "Passenger [id=" + id + ", name=" + name +
               ", age=" + age + ", prefer=" + prefer +
               ", seatNumber=" + seatNumber + "]";
    }
}
