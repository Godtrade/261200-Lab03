// 68061760 Teerapong Bangsantia
public class Patient {
    private int id;             // patient's ID
    private String name;        // patient's full name
    private int birthYear;      // patient's year of birth (CE)
    private double height;      // patient's height in centimeters
    private double weight;      // patient's weight in kilograms
    private String bloodGroup;  // patient's blood group (A, B, AB, O)
    private String phoneNumber; // patient's phone number

    // Main constructor with all 7 fields
    public Patient(int id, String name, int birthYear, double height, double weight, String bloodGroup, String phoneNumber) {
        this.id = (id > 0) ? id : 0; // ID should be positive
        this.name = (name != null && !name.trim().isEmpty()) ? name : "Unknown";

        if (1900 <= birthYear && birthYear <= 2026) // this year is 2026, no future child
            this.birthYear = birthYear;
        else
            this.birthYear = 2000;

        if (30 <= height && height <= 300) // Thai height range 30-300 cm
            this.height = height;
        else
            this.height = 160; // average Thai height

        if (0.5 <= weight && weight <= 500) // Thai weight range 0.5-500 kg
            this.weight = weight;
        else
            this.weight = 60; // average Thai weight

        // Only accept standard blood groups (A, B, AB, O)
        if (bloodGroup != null && (bloodGroup.equalsIgnoreCase("A")
                || bloodGroup.equalsIgnoreCase("B")
                || bloodGroup.equalsIgnoreCase("AB")
                || bloodGroup.equalsIgnoreCase("O"))) {
            this.bloodGroup = bloodGroup.toUpperCase();
        } else {
            this.bloodGroup = "Unknown";
        }

        // Phone number should not be empty
        if (phoneNumber != null && !phoneNumber.trim().isEmpty()) {
            this.phoneNumber = phoneNumber;
        } else {
            this.phoneNumber = "Unknown";
        }
    }

    // 5-arg constructor (constructor chaining to the 7-arg constructor)
    public Patient(int id, String name, int birthYear, double height, double weight) {
        this(id, name, birthYear, height, weight, "Unknown", "Unknown");
    }

    // Default constructor (constructor chaining to the 7-arg constructor)
    public Patient() {
        this(99, "Unknown", 2026, 160, 60, "Unknown", "Unknown");
    }

    public int getId() {
        return this.id;
    }

    public String getName() {
        return this.name;
    }

    public int getBirthYear() {
        return this.birthYear;
    }

    public double getHeight() {
        return this.height;
    }

    public double getWeight() {
        return this.weight;
    }

    public String getBloodGroup() {
        return this.bloodGroup;
    }

    public String getPhoneNumber() {
        return this.phoneNumber;
    }

    public int getAge(int currentYear) {
        // System is used after 2000 and currentYear shouldn't be less than birthYear
        if (currentYear > 2000 && currentYear >= birthYear)
            return currentYear - birthYear;
        return -1; // neg is for checking if user put year wrong
    }

    public double getBMI() {
        if (height <= 0 || weight <= 0) {
            return 0.0; // prevent divide by zero
        }
        double heightInMeters = height / 100.0; // convert cm to m first
        return weight / (heightInMeters * heightInMeters);
    }

    public String getDetails(int currentYear) {
        return "Patient Name: " + name + "\n" +
                "Patient Age: " + getAge(currentYear) + "\n" +
                "Patient Height (cm): " + height + "\n" +
                "Patient Weight (kg): " + weight + "\n" +
                "Patient Blood Group: " + bloodGroup + "\n" +
                "Patient Phone Number: " + phoneNumber + "\n" +
                String.format("Patient BMI: %.2f", getBMI());
    }
}
