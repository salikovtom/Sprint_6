package data;

public class OrderData {
    public final String name;
    public final String surname;
    public final String address;
    public final String metro;
    public final String phone;

    public final String date;
    public final String rentPeriod;
    public final String comment;

    public OrderData(String name, String surname, String address, String metro, String phone,
                     String date, String rentPeriod, String comment) {
        this.name = name;
        this.surname = surname;
        this.address = address;
        this.metro = metro;
        this.phone = phone;
        this.date = date;
        this.rentPeriod = rentPeriod;
        this.comment = comment;
    }
}