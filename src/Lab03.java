//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Lab03 {
    public static void main(String[] args) {
        int currentYear = 2026;

        // Test 5-arg constructor (uses constructor chaining)
        Patient jaifoo = new Patient(1669, "Jai Foofong", 2006, 180, 120);
        System.out.println(jaifoo.getDetails(currentYear));
        System.out.println();

        // Test valid patient with blood group and phone number (Example Usage)
        Patient validPt = new Patient(1001, "John Doe", 1978, 175.5, 78.0, "A", "123-456-7890");
        System.out.println(validPt.getDetails(currentYear));
        System.out.printf("Patient BMI: %.2f%n", validPt.getBMI());
        System.out.println();

        // Test invalid patient (negative height/weight and wrong blood group)
        Patient invalidPt = new Patient(1002, "Joe Dohn", 1990, -160.0, -65.0, "XYZ", "");
        System.out.println(invalidPt.getDetails(currentYear));
        System.out.println();

        // Test invalid currentYear
        currentYear = 1026;
        System.out.println(validPt.getDetails(currentYear));
    }
}






