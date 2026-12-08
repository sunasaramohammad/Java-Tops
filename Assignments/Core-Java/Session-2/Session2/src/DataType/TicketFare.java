package DataType;

public class TicketFare {

    public static void main(String[] args) {

        String name = "Rahul";
        int age = 62;
        int distance = 340;
        double farePerKm = 1.45;
        boolean isSeniorCitizen = true;

        System.out.println("Railway Ticket Details");
        System.out.println("----------------------");

        System.out.println("Passenger Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Distance: " + distance + " km");
        System.out.println("Fare Per Km: ₹" + farePerKm);
        System.out.println("Senior Citizen: " + isSeniorCitizen);

    }
}