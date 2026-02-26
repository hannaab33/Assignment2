package assign2;

import java.util.Scanner;

public class PatientDriverApp {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("Enter patient first name:");
        String first = input.nextLine();

        System.out.println("Enter patient middle name:");
        String middle = input.nextLine();

        System.out.println("Enter patient last name:");
        String last = input.nextLine();

        System.out.println("Enter street address:");
        String address = input.nextLine();

        System.out.println("Enter city:");
        String city = input.nextLine();

        System.out.println("Enter state:");
        String state = input.nextLine();

        System.out.println("Enter ZIP code:");
        String zip = input.nextLine();

        System.out.println("Enter phone number:");
        String phone = input.nextLine();

        System.out.println("Enter emergency contact name:");
        String emergencyContact = input.nextLine();

        System.out.println("Enter emergency contact phone number:");
        String emergencyPhone = input.nextLine();


        Patient patient = new Patient(first, middle, last,
                                      address, city, state, zip,
                                      phone, emergencyContact, emergencyPhone);

        // PROCEDURE 1
        Procedure proc1 = new Procedure();

        System.out.println("Enter procedure 1 name:");
        proc1.setProcedureName(input.nextLine());

        System.out.println("Enter procedure 1 date:");
        proc1.setProcedureDate(input.nextLine());

        System.out.println("Enter practitioner name for procedure 1:");
        proc1.setPractitionerName(input.nextLine());

        System.out.println("Enter charges for procedure 1:");
        while (!input.hasNextDouble()) {
            System.out.println("Invalid amount. Enter numeric value:");
            input.next();
        }
        proc1.setCharges(input.nextDouble());
        input.nextLine();


        // PROCEDURE 2
        System.out.println("Enter procedure 2 name:");
        String name2 = input.nextLine();

        System.out.println("Enter procedure 2 date:");
        String date2 = input.nextLine();

        Procedure proc2 = new Procedure(name2, date2);

        System.out.println("Enter practitioner name for procedure 2:");
        proc2.setPractitionerName(input.nextLine());

        System.out.println("Enter charges for procedure 2:");
        proc2.setCharges(input.nextDouble());
        input.nextLine();


        // PROCEDURE 3
        System.out.println("Enter procedure 3 name:");
        String name3 = input.nextLine();

        System.out.println("Enter procedure 3 date:");
        String date3 = input.nextLine();

        System.out.println("Enter practitioner name for procedure 3:");
        String doc3 = input.nextLine();

        System.out.println("Enter charges for procedure 3:");
        double cost3 = input.nextDouble();

        Procedure proc3 = new Procedure(name3, date3, doc3, cost3);


        // DISPLAY SECTION
        printPatient(patient);

        System.out.println();
        printProcedure(proc1);

        System.out.println();
        printProcedure(proc2);

        System.out.println();
        printProcedure(proc3);

        double total = addCharges(proc1, proc2, proc3);

        System.out.printf("\nTotal Charges: $%,.2f\n", total);

        System.out.println("\nThis program was developed by Hanna Abraham.");
        System.out.println("Due 2/25/2026.");

        input.close();
    }


    public static void printPatient(Patient p) {

        System.out.println("\nPatient Information:");
        System.out.println("Name: " + p.getFullName());
        System.out.println("Address: " + p.getFullAddress());
          System.out.println("Phone: " + p.getPhoneNumber());
        System.out.println("Emergency Contact: " + p.getEmergencyContact());
    }


    public static void printProcedure(Procedure proc) {

        System.out.println("Procedure: " + proc.getProcedureName());
        System.out.println("Date: " + proc.getProcedureDate());
        System.out.println("Practitioner: " + proc.getPractitionerName());
        System.out.printf("Charges: $%,.2f\n", proc.getCharges());
        
        
        
      
    }


    public static double addCharges(Procedure a,
                                    Procedure b,
                                    Procedure c) {

        double total = 0;
        total += a.getCharges();
        total += b.getCharges();
        total += c.getCharges();

        return total;
    }
}