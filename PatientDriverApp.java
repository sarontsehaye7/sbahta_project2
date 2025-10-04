/*
 * Class: CMSC203 
 * Instructor:Gary Thai 
 * Description: Driver class that runs Patient and Procedure
 * Due: 10/03/2025
 * Platform/compiler:  Eclipse
 */

public class PatientDriverApp {
    public static void main(String[] args) {
        // Create a patient
        Patient patient = new Patient("Jenny", " ", "Santori",
                "123 Main Street", "MyTown", "CA", "01234",
                "777-555-1212", "Bill Santori", "777-555-1212");

        // Create 3 procedures
        Procedure p1 = new Procedure("Physical Exam", "7/20/2019",
                "Dr. Irvine", 3250.00);

        Procedure p2 = new Procedure("X-ray", "7/20/2019");
        p2.setPractitioner("Dr. Jamison");
        p2.setCharge(5500.43);

        Procedure p3 = new Procedure();
        p3.setProcedureName("Blood Test");
        p3.setProcedureDate("7/20/2019");
        p3.setPractitioner("Dr. Smith");
        p3.setCharge(1400.75);

        // Display results
        displayPatient(patient);
        System.out.println();

        displayProcedure(p1);
        System.out.println();
        displayProcedure(p2);
        System.out.println();
        displayProcedure(p3);
        System.out.println();

        double total = calculateTotalCharges(p1, p2, p3);
        System.out.printf("Total Charges: $%,.2f\n\n", total);

        System.out.println("Student Name: Saron Bahta");
        System.out.println("MC#: M21212775");
        System.out.println("Due Date: 10/03/2025");
    }

    public static void displayPatient(Patient patient) {
        System.out.println(patient);
    }

    public static void displayProcedure(Procedure procedure) {
        System.out.println(procedure);
    }

    public static double calculateTotalCharges(Procedure p1, Procedure p2, Procedure p3) {
        return p1.getCharge() + p2.getCharge() + p3.getCharge();
    }
}