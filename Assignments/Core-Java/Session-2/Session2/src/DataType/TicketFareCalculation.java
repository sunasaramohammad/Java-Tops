
package DataType;

public class TicketFareCalculation {

    public static void main(String[] args) {

        String name = "Rahul";
        int age = 62;
        int distance = 340;
        double farePerKm = 1.45;
        boolean isSeniorCitizen = true;

        double baseFare;
        int reservationCharge = 40;
        int superFastCharge;
        double gst;
        double totalFare;

        // Base Fare
        baseFare = distance * farePerKm;

        // Super fast Charge using Ternary Operator
        superFastCharge = (distance > 300) ? 30 : 0;

        // GST Calculation (5%)
        gst = (baseFare + reservationCharge + superFastCharge) * 0.05;

        // Total Fare
        totalFare = baseFare + reservationCharge + superFastCharge + gst;

        System.out.println("Railway Ticket Details");
        System.out.println("----------------------");

        System.out.println("Passenger Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Distance: " + distance + " km");
        System.out.println("Fare Per Km: ₹" + farePerKm);
        System.out.println("Senior Citizen: " + isSeniorCitizen);

        System.out.println("----------------------");
        System.out.println("Base Fare: ₹" + baseFare);
        System.out.println("Reservation Charge: ₹" + reservationCharge);
        System.out.println("Superfast Charge: ₹" + superFastCharge);
        System.out.println("GST (5%): ₹" + gst);
        System.out.println("----------------------");
        System.out.println("Total Fare: ₹" + totalFare);
    }
}
