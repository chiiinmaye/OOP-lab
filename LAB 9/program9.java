import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

// Generic class
class PatientRecord<T1, T2> {

    T1 patientID;
    T2 doctorAssigned;

    // Method to add patient details
    void addRecord(T1 patientID, T2 doctorAssigned) {
        this.patientID = patientID;
        this.doctorAssigned = doctorAssigned;
    }

    // Method to display patient details
    void displayRecord() {
        System.out.println("Patient ID: " + patientID);
        System.out.println("Doctor Assigned: " + doctorAssigned);

    }
}

public class HospitalRecord {
    public static void main(String args[]) throws IOException {

        BufferedReader br = new BufferedReader(
            new InputStreamReader(System.in));

        // First patient record
        PatientRecord<String, String> p1 =
            new PatientRecord<String, String>();

        System.out.print("Enter alphanumeric Patient ID: ");
        String id1 = br.readLine();

        System.out.print("Enter Doctor Name: ");
        String doctor1 = br.readLine();

        p1.addRecord(id1, doctor1);

        // Second patient record
        PatientRecord<String, String> p2 =
            new PatientRecord<String, String>();

        System.out.print("Enter numeric Patient ID: ");
        String id2 = br.readLine();

        System.out.print("Enter Doctor Name: ");
        String doctor2 = br.readLine();

        p2.addRecord(id2, doctor2);

        // Display records
        System.out.println("\nHOSPITAL PATIENT RECORDS");

        p1.displayRecord();
        p2.displayRecord();

        br.close();
        System.out.println("Chinmaye R 1WN25CS055");
    }
}
