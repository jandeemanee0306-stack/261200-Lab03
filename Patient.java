//680610796 Siriphum Udthakhum
public class Patient {
    private int id;        // patient's ID
    private String name;   // patient's full name
    private int birthYear; // patient's year of birth (CE)
    private double height; // patient's height in centimeters
    private double weight; // patient's weight in kilograms
    private String bloodGroup;   // patient's blood group (A, B, AB, O)
    private String phoneNumber;  // patient's phone number

    private boolean validateNameLength(String name) {
        // name is valid when its length is not more than 30 characters
        return (name.length() <= 30);
    }
    private boolean validateBloodGroup(String bloodGroup) {
        // blood group is valid when it is A, B, AB or O
        return bloodGroup != null &&
                (bloodGroup.equals("A") || bloodGroup.equals("B") ||
                        bloodGroup.equals("AB") || bloodGroup.equals("O"));
    }

    public Patient(int id, String name, int birthYear, double height, double weight,
                   String bloodGroup, String phoneNumber) {
        this.id = id;                                       // store the id as given (no validation)

        if (validateNameLength(name))                       // check name length
            this.name = name;                               // valid name, store it
        else
            this.name = "Unknown";                          // default name when the name is too long

        if (1900 <= birthYear && birthYear <= 2026)         // check birth year range: 1900 to 2026 (this year)
            this.birthYear = birthYear;                     // valid birth year, store it
        else
            this.birthYear = 2000;                          // assume that default birth year is 2000

        if (30 <= height && height <= 300)                  // check height range: 30-300 cm
            this.height = height;                           // valid height, store it
        else
            this.height = 160;                              // default is the average Thai height

        if (0.5 <= weight && weight <= 500)                 // check weight range: 0.5-500 kg
            this.weight = weight;                           // valid weight, store it
        else
            this.weight = 60;                               // default is the average Thai weight

        if (validateBloodGroup(bloodGroup))                 // check blood group
            this.bloodGroup = bloodGroup;                   // valid blood group, store it
        else
            this.bloodGroup = "Unknown";                    // default when invalid

        if (phoneNumber != null && !phoneNumber.isBlank())  // check phone number is not empty
            this.phoneNumber = phoneNumber;                 // valid phone number, store it
        else
            this.phoneNumber = "Unknown";                   // default when empty
    }

    // Homework
    // 5-parameter constructor: chains to the main (7-parameter) constructor with default values
    public Patient(int id, String name, int birthYear, double height, double weight) {
        this(id, name, birthYear, height, weight, "Unknown", "Unknown");
    }

    public Patient() {
        this(999, "Unknown", 2026, 160, 60);    // call the main constructor with default values
    }
    public int getId() {
        return id;
    }                  // return the patient's ID
    public String getName() {
        return name;
    }           // return the patient's name
    public int getBirthYear() {
        return birthYear;
    }    // return the patient's birth year
    public double getHeight() {
        return height;
    }       // return the patient's height (cm)
    public double getWeight() {
        return weight;
    }       // return the patient's weight (kg)

    // Homework
    public String getBloodGroup() {
        return bloodGroup;
    }   // return the patient's blood group
    public String getPhoneNumber() {
        return phoneNumber;
    } // return the patient's phone number

    public int getAge(int currentYear) {
        if (currentYear >= 2000)                        // assumption is that the system is used after 2000
            return currentYear - birthYear;             // age = current year - birth year
        return -1;                                      // -1 mean the current year is invalid
    }

    // Homework
    public double getBMI() {
        double heightInMeters = height / 100.0;              // convert cm to m
        return weight / (heightInMeters * heightInMeters);   // BMI = kg / m^2
    }

    public String getDetails(int currentYear) {
        return "Patient Name: " + name + "\n" +
                "Patient Age: " + getAge(currentYear) + "\n" +
                "Patient Height (cm): " + height + "\n" +
                "Patient Weight (kg): " + weight + "\n";
    }
}