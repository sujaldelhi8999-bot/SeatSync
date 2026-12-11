
public class Customer {

    int customerID;
    String name;
    String email;
    String contact;

    Customer(int customerID, String name, String email, String contact) {
        this.customerID = customerID;
        this.name = name;
        this.email = email;
        this.contact = contact;
    }

    void displaycustomer() {
        System.out.println("Customer ID : " + customerID);
        System.out.println("Name : " + name);
        System.out.println("Email : " + email);
        System.out.println("Contact : " + contact);
    }

    void updateEmail(String newemail) {
        if (newemail != null && newemail.contains("@")) {
            email = newemail;
            System.out.println("Email updated successfully");
        } else {
            System.out.println("Invalid email");
        }
    }

    void updateCOntact(String newcon) {
        if (newcon != null && newcon.length() == 10) {
            contact = newcon;
            System.out.println("Contact updated successfully");
        } else {
            System.out.println("Invalid number");
        }
    }
}
