public class Main {
    public static void main(String[] args) {
        int currentYear = 2026;

        // Test valid patient
        Patient validPt = new Patient(
                1001, "John Doe", 1978, 175.5, 78.0,
                "A", "123-456-7890"
        );
        System.out.println(validPt.getDetails(currentYear));
        System.out.printf("Patient BMI: %.2f%n", validPt.getBMI());
        System.out.println("Blood group: " + validPt.getBloodGroup());
        System.out.println("Phone number: " + validPt.getPhoneNumber());

        // Test invalid patient
        Patient invalidPt = new Patient(
                1002, "Joe Dohn", 1990, -160.0, -65.0,
                "X", ""
        );
        System.out.println(invalidPt.getDetails(currentYear));
        System.out.printf("Patient BMI: %.2f%n", invalidPt.getBMI());
        System.out.println("Blood group: " + invalidPt.getBloodGroup());
        System.out.println("Phone number: " + invalidPt.getPhoneNumber());
        // Test invalid currentYear
        currentYear = 1026;
        System.out.println(validPt.getDetails(currentYear));
    }
}