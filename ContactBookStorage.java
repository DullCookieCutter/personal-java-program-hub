/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package programhub;

/**
 *
 * @author KevinCabasog <kevincabasog>
 */
public class ContactBookStorage {
    
    private String contactName;
    private String phoneNumber;
    private String contactEmail;
    
    public ContactBookStorage(String contactName, String phoneNumber, String contactEmail) {
        this.contactName = contactName;
        this.phoneNumber = phoneNumber;
        this.contactEmail = contactEmail;
    }
    
    public String getContactName() {
        return contactName;
    }
    public String getPhoneNumber() {
        return phoneNumber;
    }
    public String getContactEmail() {
        return contactEmail;
    }
    
    @Override
    public String toString() {
        return "Contact Name: " + contactName + "\nPhone Number: " + phoneNumber + "\nEmail Address: " + contactEmail + "\n";
    }
}
