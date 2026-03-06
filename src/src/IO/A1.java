package IO;

import java.io.*;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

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
