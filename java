import java.util.Scanner;
import java.io.*;

class Hospital {
    String hospitalName, location;

    Hospital(String hospitalName, String location) {
        this.hospitalName = hospitalName;
        this.location = location;
    }
}

class Ambulance extends Hospital {
    String ambulanceId, driverName, patientName;
    int patientAge;

    Ambulance(String hospitalName, String location, String ambulanceId,
              String driverName, String patientName, int patientAge) {
        super(hospitalName, location);
        this.ambulanceId = ambulanceId;
        this.driverName = driverName;
        this.patientName = patientName;
        this.patientAge = patientAge;
    }

    void display() {
        System.out.println("Hospital Name: " + hospitalName);
        System.out.println("Location: " + location);
        System.out.println("Ambulance ID: " + ambulanceId);
        System.out.println("Driver Name: " + driverName);
        System.out.println("Patient Name: " + patientName);
        System.out.println("Patient Age: " + patientAge);
    }

    void checkHospital() throws Exception {

        BufferedReader br = new BufferedReader(new FileReader("bed.txt"));

        String hospital, icuBeds, blood, doctor;
        int distance;

        while ((hospital = br.readLine()) != null) {

            distance = Integer.parseInt(br.readLine());
            icuBeds = br.readLine();
            blood = br.readLine();
            doctor = br.readLine();

            if (hospitalName.equalsIgnoreCase(hospital)) {

                if (distance <= 200) {
                    System.out.println("\nHospital Found Within 200m");
                    System.out.println("Distance: " + distance + " m");
                    System.out.println("ICU Beds: " + icuBeds);
                    System.out.println("Blood Availability: " + blood);
                    System.out.println("Doctors Available: " + doctor);
                } else {
                    System.out.println("\nHospital Found");
                    System.out.println("Distance: " + distance + " m");
                    System.out.println("Hospital is more than 200m away.");
                }

                br.close();
                return;
            }
        }

        System.out.println("Hospital not found.");
        br.close();
    }
}

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {

            System.out.print("Enter Hospital Name: ");
            String hospitalInput = sc.nextLine();

            System.out.print("Enter Hospital Location: ");
            String locationInput = sc.nextLine();

            System.out.print("Enter Ambulance ID: ");
            String ambulanceId = sc.nextLine();

            System.out.print("Enter Driver Name: ");
            String driverName = sc.nextLine();

            System.out.print("Enter Patient Name: ");
            String patientName = sc.nextLine();

            System.out.print("Enter Patient Age: ");
            int patientAge = sc.nextInt();

            Ambulance ambulance = new Ambulance(
                    hospitalInput,
                    locationInput,
                    ambulanceId,
                    driverName,
                    patientName,
                    patientAge);

            System.out.println("\n----- Ambulance Details -----");
            ambulance.display();

            System.out.println("\n----- Hospital Details -----");
            ambulance.checkHospital();

        } catch (Exception e) {
            System.out.println("Not found");
        }

        sc.close();
    }
}
