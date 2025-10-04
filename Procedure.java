/*
 * Class: CMSC203 
 * Instructor: Gary Thai
 * Description: Procedure class that stores procedure details
 * Due: 10/03/2025
 * Platform/compiler:  Eclipse
 */

public class Procedure {
    private String procedureName;
    private String procedureDate;
    private String practitioner;
    private double charge;

    // No-arg constructor
    public Procedure() {}

    // Constructor with name and date
    public Procedure(String procedureName, String procedureDate) {
        this.procedureName = procedureName;
        this.procedureDate = procedureDate;
    }

    // Constructor with all attributes
    public Procedure(String procedureName, String procedureDate,
                     String practitioner, double charge) {
        this.procedureName = procedureName;
        this.procedureDate = procedureDate;
        this.practitioner = practitioner;
        this.charge = charge;
    }

    // Getters and setters
    public String getProcedureName() { return procedureName; }
    public void setProcedureName(String procedureName) { this.procedureName = procedureName; }

    public String getProcedureDate() { return procedureDate; }
    public void setProcedureDate(String procedureDate) { this.procedureDate = procedureDate; }

    public String getPractitioner() { return practitioner; }
    public void setPractitioner(String practitioner) { this.practitioner = practitioner; }

    public double getCharge() { return charge; }
    public void setCharge(double charge) { this.charge = charge; }

    @Override
    public String toString() {
        return "Procedure: " + procedureName + "\n" +
               "ProcedureDate: " + procedureDate + "\n" +
               "Practitioner: " + practitioner + "\n" +
               String.format("Charge: $%,.2f", charge);
    }
}