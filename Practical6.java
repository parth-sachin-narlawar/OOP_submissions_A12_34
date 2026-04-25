import java.util.Scanner;

class InvalidNameException extends Exception {
    public InvalidNameException(String message) {
        super(message);
    }
}

class InvalidIDException extends Exception {
    public InvalidIDException(String message) {
        super(message);
    }
}

class InvalidMobileException extends Exception {
    public InvalidMobileException(String message) {
        super(message);
    }
}

class InvalidAgeException extends Exception {
    public InvalidAgeException(String message) {
        super(message);
    }
}

class Patient {
    private String patientName;
    private String patientId;
    private String mobileNumber;
    private int age;

    public Patient(String name, String id, String mobile, int age) throws Exception {
        if (name == null || name.trim().isEmpty()) {
            throw new InvalidNameException("Patient name should not be null.");
        }
        
        if (!id.startsWith("P") || !id.substring(1).matches("\\d+")) {
            throw new InvalidIDException("Patient ID must start with 'P' followed by digits.");
        }

        if (mobile.length() != 10 || !mobile.matches("\\d+")) {
            throw new InvalidMobileException("Mobile number must contain exactly 10 digits");
        }

        if (age <= 0) {
            throw new InvalidAgeException("Age must be greater than 0.");
        }

        this.patientName = name;
        this.patientId = id;
        this.mobileNumber = mobile;
        this.age = age;
    }

    public void displaySuccess() {
        System.out.println("Patient details added successfully");
    }
}

public class Practical6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.println("Enter Patient Details");
            System.out.print("Patient Name: ");
            String name = sc.nextLine();

            System.out.print("Patient ID: ");
            String id = sc.nextLine();

            System.out.print("Mobile Number: ");
            String mobile = sc.nextLine();

            System.out.print("Age: ");
            String ageInput = sc.nextLine();
            int age = Integer.parseInt(ageInput);

            Patient p = new Patient(name, id, mobile, age);
            p.displaySuccess();

        } catch (NumberFormatException e) {
            System.out.println("Error: Age must be a valid number");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            sc.close();
        }
    }
}