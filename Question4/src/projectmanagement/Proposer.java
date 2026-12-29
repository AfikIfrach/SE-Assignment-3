package projectmanagement;

public class Proposer {
    private String firstName;
    private String lastName;
    private String email;
    private String phone;
    private String organization;

    public Proposer(String firstName, String lastName, String email,
                    String phone, String organization){
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.phone = phone;
        this.organization = organization;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getEmail() {
        return email;
    }

    public String getPhone() {
        return phone;
    }

    public String getOrganization() {
        return organization;
    }
}
