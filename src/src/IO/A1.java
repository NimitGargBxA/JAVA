package IO;

import java.io.*;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

class Customer implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;

    private int index;
    public int newIndex = 5;
    private String customerId;
    private String firstName;
    private String lastName;
    private String company;
    private String city;
    private String country;
    private String phone1;
    private String phone2;
    private String email;
    private Date subscriptionDate;
    private String website;

    public Customer(int index, String customerId, String firstName, String lastName,
                    String company, String city, String country,
                    String phone1, String phone2, String email,
                    Date subscriptionDate, String website) {
        this.index = index;
        this.customerId = customerId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.company = company;
        this.city = city;
        this.country = country;
        this.phone1 = phone1;
        this.phone2 = phone2;
        this.email = email;
        this.subscriptionDate = subscriptionDate;
        this.website = website;
    }

    public int getIndex() {
        return index;
    }

    public void setIndex(int index) {
        this.index = index;
    }

    public int getNewIndex() {
        return newIndex;
    }

    public void setNewIndex(int newIndex) {
        this.newIndex = newIndex;
    }

    public String getCustomerId() {
        return customerId;
    }

    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getCompany() {
        return company;
    }

    public void setCompany(String company) {
        this.company = company;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getPhone1() {
        return phone1;
    }

    public void setPhone1(String phone1) {
        this.phone1 = phone1;
    }

    public String getPhone2() {
        return phone2;
    }

    public void setPhone2(String phone2) {
        this.phone2 = phone2;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Date getSubscriptionDate() {
        return subscriptionDate;
    }

    public void setSubscriptionDate(Date subscriptionDate) {
        this.subscriptionDate = subscriptionDate;
    }

    public String getWebsite() {
        return website;
    }

    public void setWebsite(String website) {
        this.website = website;
    }

    @Override
    public String toString() {
        return "Customer{" +
                "index=" + index +
                ", customerId=" + customerId +
                ", name='" + firstName + " " + lastName + '\'' +
                ", company='" + company + '\'' +
                ", city='" + city + '\'' +
                ", country='" + country + '\'' +
                ", phone1='" + phone1 + '\'' +
                ", phone2='" + phone2 + '\'' +
                ", email='" + email + '\'' +
                ", subscriptionDate=" + subscriptionDate +
                ", website='" + website + '\'' +
                '}';
    }
}

public class A1 {
    public static void main(String[] args) {
        String csvFile = "C:\\Users\\NimitGarg\\OneDrive - Bounteous\\Desktop\\JAVA\\src\\src\\IO\\customers-100.csv";
        String line;

        List<Customer> customers = new ArrayList<>();
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");

        try (BufferedReader br = new BufferedReader(new FileReader(csvFile))) {
            br.readLine();

            while ((line = br.readLine()) != null) {
                String[] fields = line.split(",(?=(?:[^\"]*\"[^\"]*\")*[^\"]*$)");

                if (fields.length < 11) {
                    System.err.println("Skipping row due to missing values: " + line);
                    continue;
                }

                try {
                    int index = Integer.parseInt(fields[0].trim());
                    String customerId = fields[1].trim(); 
                    String firstName = fields[2].trim();
                    String lastName = fields[3].trim();
                    String company = fields[4].trim();
                    String city = fields[5].trim();
                    String country = fields[6].trim();
                    String phone1 = fields[7].trim();
                    String phone2 = fields[8].trim();
                    String email = fields[9].trim();

                    Date subscriptionDate = null;
                    try {
                        subscriptionDate = dateFormat.parse(fields[10].trim());
                    } catch (ParseException e) {
                        System.err.println("Invalid date, skipping row: " + line);
                        continue;
                    }

                    String website = fields[11].trim();

                    Customer customer = new Customer(index, customerId, firstName, lastName,
                            company, city, country, phone1, phone2, email, subscriptionDate, website);
                    customers.add(customer);

                } catch (NumberFormatException e) {
                    System.err.println("Skipping row due to number format error: " + line);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        System.out.println("Total number of successfully loaded customers: " + customers.size());

        String fileName = "customer.ser";

        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(fileName))) {
            oos.writeObject(customers);
            System.out.println("Serialization complete. Records stored: " + customers.size());
        } catch (IOException e) {
            e.printStackTrace();
        }

        List<Customer> loadedCustomers = null;
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(fileName))) {
            loadedCustomers = (List<Customer>) ois.readObject();
            System.out.println("Deserialization complete. Records loaded: " + loadedCustomers.size());
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }

        for(Customer c: loadedCustomers){
            System.out.println(c.newIndex);
            break;
        }

        if (loadedCustomers != null) {
            if (customers.size() == loadedCustomers.size()) {
                System.out.println("Record count matches before and after serialization.");
            } else {
                System.out.println("Record count mismatch!");
            }
        }
    }
}
