package assign2;

public class Procedure {

    private String procedureName;
    private String procedureDate;
    private String practitionerName;
    private double charges;

    // default constructor
    public Procedure() {
        procedureName = "";
        procedureDate = "";
        practitionerName = "";
        charges = 0.0;
    }

    // partial constructor
    public Procedure(String name, String date) {
        procedureName = name;
        procedureDate = date;
        practitionerName = "";
        charges = 0.0;
    }

    // full constructor
    public Procedure(String name, String date,
                     String doctor, double cost) {

        procedureName = name;
        procedureDate = date;
        practitionerName = doctor;

        if (cost < 0) {
            charges = 0;   // prevent negative charges
        } else {
            charges = cost;
        }
    }

    public void setProcedureName(String name) {
        procedureName = name;
    }

    public void setProcedureDate(String date) {
        procedureDate = date;
    }

    public void setPractitionerName(String docName) {
        practitionerName = docName;
    }

    public void setCharges(double amount) {

    	
    	// quick check so negative numbers don't mess up totals
        if (amount < 0) {
            charges = 0;
        } else {
            charges = amount;
        }
    }

    public String getProcedureName() {
        return procedureName;
    }

    public String getProcedureDate() {
        return procedureDate;
    }

    public String getPractitionerName() {
        return practitionerName;
    }

    public double getCharges() {
        return charges;
    }
}
