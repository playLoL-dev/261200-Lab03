// 680610766 Paniti Lertvijitsub

public class Patient {
    private int id;                // patient's ID
    private String name;           // patient's full name
    private int birthYear;         // patient's year of birth (CE)
    private double height;         // patient's height in centimeters
    private double weight;         // patient's weight in kilograms
    private String bloodGroup;     // patient's blood group (A, B, AB, O with optional +/-)
    private String phoneNumber;    // patient's phone number (digits and dashes)

    public Patient(int id, String name, int birthYear, double height, double weight) {
        this.id = id;
        this.name = name;
        if (birthYear <= 2026)              // this year is 2026
            this.birthYear = birthYear;
        else
            this.birthYear = 2000;
        if (30 <= height && height <= 300)  // Thai height range 30-300 cm
            this.height = height;
        else
            this.height = 160;              // average Thai height based on wikipedia
        if (0.5 <= weight && weight <= 500) // Thai weight range 0.5-500 kg
            this.weight = weight;
        else
            this.weight = 60;               // average Thai weight based on wikipedia

        if (bloodGroup != null && bloodGroup.toUpperCase().matches("(A|B|AB|O)[+-]?"))
            this.bloodGroup = bloodGroup.toUpperCase();
        else
            this.bloodGroup = "Unknown";
        if (phoneNumber != null && phoneNumber.matches("[0-9-]{9,15}"))
            this.phoneNumber = phoneNumber;
        else
            this.phoneNumber = "Unknown";
    }

    public Patient() {
        // if nothing is provided, id = 999, name is "Unknown", yob=2026, use default height and weight
        this(999,"Unknown", 2026, 160, 60);
    }

    public int getId() {return this.id;}
    public String getName() {return this.name;}
    public int getBirthYear() {return this.birthYear;}
    public double getHeight() { return this.height;}
    public double getWeight() {return this.weight;}
    public String getBloodGroup() {return this.bloodGroup;}
    public String getPhoneNumber() {return this.phoneNumber;}

    public int getAge(int currentYear){
        if (currentYear > 2000) // assumption is that the system is used after 2000
            return currentYear - birthYear;
        return -1;              // id below 1 will be marked "high attention"
    }

    public double getBMI() {
        double heightInMeters = height / 100.0;
        return weight / (heightInMeters * heightInMeters); // return value BMI 
    }

    public String getDetails(int currentYear) {
        return "Patient Name: " + name + "\n" +
                "Patient Age: " + getAge(currentYear) + "\n" +
                "Patient Height (cm): " + height + "\n" +
                "Patient Weight (kg): " + weight;
                "Patient Blood Group: " + bloodGroup + "\n" +
                "Patient Phone Number: " + phoneNumber;
    }
}
