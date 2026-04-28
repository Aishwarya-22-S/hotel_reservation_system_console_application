import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class Customer {

    private int id;
    private String name;
    private String phone;
    private String email;

    private static final String FILE_NAME = "customer.txt";

    // Collection (ArrayList)
    private static List<Customer> customerList = new ArrayList<>();

    // Constructor
    public Customer(int id, String name, String phone, String email) {
        this.id = id;
        this.name = name;
        this.phone = phone;
        this.email = email;
    }

    // ================= SAVE =================
    public void save() {

        // Add to collection
        customerList.add(this);

        // Save to file
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME, true))) {
            bw.write(id + "," + name + "," + phone + "," + email);
            bw.newLine();
            System.out.println("Customer Added Successfully!");
        } catch (IOException e) {
            System.out.println("Error writing to file: " + e.getMessage());
        }
    }

    // ================= LOAD FROM FILE TO COLLECTION =================
    public static void loadFromFile() {

        customerList.clear();

        File file = new File(FILE_NAME);
        if (!file.exists()) return;

        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {

            String line;

            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");

                if (data.length == 4) {
                    Customer c = new Customer(
                            Integer.parseInt(data[0]),
                            data[1],
                            data[2],
                            data[3]
                    );
                    customerList.add(c);
                }
            }

        } catch (IOException e) {
            System.out.println("Error loading file.");
        }
    }

    // ================= DISPLAY USING COLLECTION =================
    public static void displayAll() {

        if (customerList.isEmpty()) {
            System.out.println("No customers available.");
            return;
        }

        System.out.println("\n--- Customer List (From Collection) ---");

        for (Customer c : customerList) {
            System.out.println("ID: " + c.id +
                    ", Name: " + c.name +
                    ", Phone: " + c.phone +
                    ", Email: " + c.email);
        }
    }

    // ================= UPDATE =================
    public static void update(int updateId, String newPhone) {

        boolean found = false;

        for (Customer c : customerList) {
            if (c.id == updateId) {
                c.phone = newPhone;
                found = true;
                System.out.println("Customer Updated Successfully!");
                break;
            }
        }

        if (!found) {
            System.out.println("Customer ID not found.");
            return;
        }

        // Rewrite file after update
        saveAllToFile();
    }

    // ================= DELETE =================
    public static void delete(int deleteId) {

        boolean found = false;

        for (Customer c : customerList) {
            if (c.id == deleteId) {
                customerList.remove(c);
                found = true;
                System.out.println("Customer Deleted Successfully!");
                break;
            }
        }

        if (!found) {
            System.out.println("Customer ID not found.");
            return;
        }

        // Rewrite file after delete
        saveAllToFile();
    }

    // ================= SAVE ENTIRE COLLECTION TO FILE =================
    private static void saveAllToFile() {

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME))) {

            for (Customer c : customerList) {
                bw.write(c.id + "," + c.name + "," + c.phone + "," + c.email);
                bw.newLine();
            }

        } catch (IOException e) {
            System.out.println("Error saving file.");
        }
    }
}