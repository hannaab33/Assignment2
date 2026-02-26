package assign2;

public class Patient {

    private String firstName;
    private String middleName;
    private String lastName;

    private String streetAddress;
    private String city;
    private String state;
    private String zipCode;

    private String phoneNumber;
    private String emergencyName;
    private String emergencyPhone;


    // constructor
    public Patient(String fName, String mName, String lName,
                   String address, String cityName, String st, String zip,
                   String phone, String eName, String ePhone) {

        firstName = fName;
        middleName = mName;
        lastName = lName;

        streetAddress = address;
        city = cityName;
        state = st;
        zipCode = zip;

        phoneNumber = phone;
        emergencyName = eName;
        emergencyPhone = ePhone;
    }

    public String getFullName() {

        // if the middle name is missing 
        if (middleName == null || middleName.trim().isEmpty()) {
            return firstName + " " + lastName;
        }

        return firstName + " " + middleName + " " + lastName;
    }

    public String getFullAddress() {
        return streetAddress + ", " + city + ", " + state + " " + zipCode;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public String getEmergencyContact() {

        if (emergencyName == null || emergencyName.isEmpty()) {
            return "None Provided";
        }

        return emergencyName + " - " + emergencyPhone;
    }
}

