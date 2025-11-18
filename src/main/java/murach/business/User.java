package murach.business;

import java.io.Serializable;
import java.util.regex.Pattern;


public class User implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private String firstName;
    private String lastName;
    private String email;
    private String dateOfBirth;
    private String source;
    private boolean interestedInAnnouncements;
    private boolean interestedInEmailAnnouncements;
    private String preferredContact;  // email, emailonly, post
    
    // Email validation pattern
    private static final Pattern EMAIL_PATTERN = 
        Pattern.compile("^[A-Za-z0-9+_.-]+@(.+)$");
    
    public User() {
        firstName = "";
        lastName = "";
        email = "";
        dateOfBirth = "";
        source = "Search engine";
        interestedInAnnouncements = false;
        interestedInEmailAnnouncements = false;
        preferredContact = "email";
    }
    
    public User(String firstName, String lastName, String email) {
        this();
        this.firstName = firstName.trim();
        this.lastName = lastName.trim();
        this.email = email.trim();
    }
    
    // Validation methods
    public boolean isValidEmail() {
        return email != null && EMAIL_PATTERN.matcher(email).matches();
    }
    
    public boolean isValidFirstName() {
        return firstName != null && !firstName.isEmpty() && firstName.length() <= 50;
    }
    
    public boolean isValidLastName() {
        return lastName != null && !lastName.isEmpty() && lastName.length() <= 50;
    }
    
    public boolean isValid() {
        return isValidFirstName() && isValidLastName() && isValidEmail();
    }
    
    // Getters and Setters
    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName != null ? firstName.trim() : "";
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName != null ? lastName.trim() : "";
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email != null ? email.trim() : "";
    }
    
    public String getDateOfBirth() {
        return dateOfBirth;
    }
    
    public void setDateOfBirth(String dateOfBirth) {
        this.dateOfBirth = dateOfBirth != null ? dateOfBirth : "";
    }
    
    public String getSource() {
        return source;
    }
    
    public void setSource(String source) {
        this.source = source != null ? source : "Search engine";
    }
    
    public boolean isInterestedInAnnouncements() {
        return interestedInAnnouncements;
    }
    
    public void setInterestedInAnnouncements(boolean interested) {
        this.interestedInAnnouncements = interested;
    }
    
    public boolean isInterestedInEmailAnnouncements() {
        return interestedInEmailAnnouncements;
    }
    
    public void setInterestedInEmailAnnouncements(boolean interested) {
        this.interestedInEmailAnnouncements = interested;
    }
    
    public String getPreferredContact() {
        return preferredContact;
    }
    
    public void setPreferredContact(String contact) {
        this.preferredContact = contact != null ? contact : "email";
    }
    
    @Override
    public String toString() {
        return "User{" +
                "firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", email='" + email + '\'' +
                ", dateOfBirth='" + dateOfBirth + '\'' +
                ", source='" + source + '\'' +
                ", interestedInAnnouncements=" + interestedInAnnouncements +
                ", interestedInEmailAnnouncements=" + interestedInEmailAnnouncements +
                ", preferredContact='" + preferredContact + '\'' +
                '}';
    }
}