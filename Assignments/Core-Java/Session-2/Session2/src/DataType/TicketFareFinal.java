package DataType;

public class TicketFareFinal {
	public static void main(String[] args) {
		String name = "Rahul";
        int age = 62;
        int distance = 340;
        double farePerKm = 1.45;
        boolean isSeniorCitizen = true;

        int reservationCharge = 40;
        int superFastCharge;
        double baseFare;
        double concession;
        double gst;
        double totalFare;
        

        // Check Eligibility
        boolean eligible = (age >= 60) && (isSeniorCitizen == true);

        // Base Fare
        baseFare = distance * farePerKm;

        // 40% Concession using Ternary Operator
        concession = eligible ? baseFare * 0.40 : 0;

        baseFare = baseFare - concession;

        // Superfast Charge
        superFastCharge = (distance > 300) ? 30 : 0;

        // GST Calculation (5%)
        gst = (baseFare + reservationCharge + superFastCharge) * 0.05;

        // Total Fare
        totalFare = baseFare + reservationCharge + superFastCharge + gst;
        
     // Type Casting
        int amount = (int) totalFare;
        
     // Math.round()
        int roundedAmount = (int) Math.round(totalFare);

        System.out.println("Railway Ticket Details");
        System.out.println("----------------------");

        System.out.println("Passenger Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Distance: " + distance + " km");
        System.out.println("Senior Citizen: " + isSeniorCitizen);
        System.out.println("Eligible: " + eligible);

        System.out.println("----------------------");
        System.out.println("Original Base Fare: ₹" + (distance * farePerKm));
        System.out.println("Concession (40%): ₹" + concession);
        System.out.println("Final Base Fare: ₹" + baseFare);
        System.out.println("Reservation Charge: ₹" + reservationCharge);
        System.out.println("Superfast Charge: ₹" + superFastCharge);
        System.out.println("GST (5%): ₹" + gst);
        System.out.println("----------------------");
        System.out.println("Total Fare: ₹" + totalFare);
        System.out.println("Amount using (int): ₹" + amount);
        System.out.println("Amount using Math.round(): ₹" + roundedAmount);
	}

}
