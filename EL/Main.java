package EL;
import java.util.Scanner;
import java.time.LocalDate;

/* ===================== ABSTRACT CLASS ===================== */
abstract class BaseEntity {

    protected int id;
    protected LocalDate createdDate;

    BaseEntity(int id) {
        this.id = id;
        this.createdDate = LocalDate.now();
    }

    public abstract void display();
}

/* ===================== CLASS 1 : HOTEL ===================== */
class Hotel extends BaseEntity {

    private String hotelName;
    private String city;
    private String state;
    private String country;
    private String phone;
    private String email;
    private String hotelType;
    private int totalRooms;
    private int availableRooms;
    private double rating;

    Hotel(int id, String hotelName, String city, String state, String country,
          String phone, String email, String hotelType,
          int totalRooms, int availableRooms, double rating) {

        super(id);
        this.hotelName = hotelName;
        this.city = city;
        this.state = state;
        this.country = country;
        this.phone = phone;
        this.email = email;
        this.hotelType = hotelType;
        this.totalRooms = totalRooms;
        this.availableRooms = availableRooms;
        this.rating = rating;
    }

    public void display() {
        System.out.println("\n=== HOTEL DETAILS ===");
        System.out.println("Hotel ID: " + id);
        System.out.println("Hotel Name: " + hotelName);
        System.out.println("City: " + city);
        System.out.println("State: " + state);
        System.out.println("Country: " + country);
        System.out.println("Phone: " + phone);
        System.out.println("Email: " + email);
        System.out.println("Hotel Type: " + hotelType);
        System.out.println("Total Rooms: " + totalRooms);
        System.out.println("Available Rooms: " + availableRooms);
        System.out.println("Rating: " + rating);
    }
}

/* ===================== CLASS 2 : CUSTOMER ===================== */
class Customer extends BaseEntity {

    private String name;
    private int age;
    private String gender;
    private String phone;
    private String email;
    private String city;
    private String state;
    private String nationality;
    private String idProof;

    Customer(int id, String name, int age, String gender,
             String phone, String email, String city,
             String state, String nationality, String idProof) {

        super(id);
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.phone = phone;
        this.email = email;
        this.city = city;
        this.state = state;
        this.nationality = nationality;
        this.idProof = idProof;
    }

    public void display() {
        System.out.println("\n=== CUSTOMER DETAILS ===");
        System.out.println("Customer ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Gender: " + gender);
        System.out.println("Phone: " + phone);
        System.out.println("Email: " + email);
        System.out.println("City: " + city);
        System.out.println("State: " + state);
        System.out.println("Nationality: " + nationality);
        System.out.println("ID Proof: " + idProof);
    }
}

/* ===================== CLASS 3 : ROOM ===================== */
class Room extends BaseEntity {

    private int roomNumber;
    private int floorNumber;
    private int capacity;
    private String roomType;
    private String bedType;
    private String view;
    private double price;
    private boolean ac;
    private boolean wifi;
    private String status;

    Room(int id, int roomNumber, int floorNumber, int capacity,
         String roomType, String bedType, String view,
         double price, boolean ac, boolean wifi, String status) {

        super(id);
        this.roomNumber = roomNumber;
        this.floorNumber = floorNumber;
        this.capacity = capacity;
        this.roomType = roomType;
        this.bedType = bedType;
        this.view = view;
        this.price = price;
        this.ac = ac;
        this.wifi = wifi;
        this.status = status;
    }

    public void display() {
        System.out.println("\n=== ROOM DETAILS ===");
        System.out.println("Room ID: " + id);
        System.out.println("Room Number: " + roomNumber);
        System.out.println("Floor Number: " + floorNumber);
        System.out.println("Capacity: " + capacity);
        System.out.println("Room Type: " + roomType);
        System.out.println("Bed Type: " + bedType);
        System.out.println("View: " + view);
        System.out.println("Price per night: $" + price);
        System.out.println("AC Available: " + (ac ? "Yes" : "No"));
        System.out.println("WiFi Available: " + (wifi ? "Yes" : "No"));
        System.out.println("Status: " + status);
    }
}

/* ===================== CLASS 4 : RESERVATION ===================== */
class Reservation extends BaseEntity {

    private int customerId;
    private int roomId;
    private LocalDate checkInDate;
    private LocalDate checkOutDate;
    private int numberOfGuests;
    private double totalAmount;
    private double advancePaid;
    private double balanceAmount;
    private String bookingStatus;
    private String bookingSource;

    Reservation(int id, int customerId, int roomId,
                LocalDate checkInDate, LocalDate checkOutDate,
                int numberOfGuests, double totalAmount,
                double advancePaid, String bookingStatus,
                String bookingSource) {

        super(id);
        this.customerId = customerId;
        this.roomId = roomId;
        this.checkInDate = checkInDate;
        this.checkOutDate = checkOutDate;
        this.numberOfGuests = numberOfGuests;
        this.totalAmount = totalAmount;
        this.advancePaid = advancePaid;
        this.balanceAmount = totalAmount - advancePaid;
        this.bookingStatus = bookingStatus;
        this.bookingSource = bookingSource;
    }

    public void display() {
        System.out.println("\n=== RESERVATION DETAILS ===");
        System.out.println("Reservation ID: " + id);
        System.out.println("Customer ID: " + customerId);
        System.out.println("Room ID: " + roomId);
        System.out.println("Check-In Date: " + checkInDate);
        System.out.println("Check-Out Date: " + checkOutDate);
        System.out.println("Number of Guests: " + numberOfGuests);
        System.out.println("Total Amount: $" + totalAmount);
        System.out.println("Advance Paid: $" + advancePaid);
        System.out.println("Balance Amount: $" + balanceAmount);
        System.out.println("Booking Status: " + bookingStatus);
        System.out.println("Booking Source: " + bookingSource);
    }
}

/* ===================== CLASS 5 : PAYMENT ===================== */
class Payment extends BaseEntity {

    private int reservationId;
    private double amount;
    private double tax;
    private double discount;
    private String paymentMethod;
    private String transactionId;
    private LocalDate paymentDate;
    private String paymentStatus;
    private String currency;
    private String remarks;

    Payment(int id, int reservationId, double amount,
            double tax, double discount,
            String paymentMethod, String transactionId,
            String paymentStatus, String currency, String remarks) {

        super(id);
        this.reservationId = reservationId;
        this.amount = amount;
        this.tax = tax;
        this.discount = discount;
        this.paymentMethod = paymentMethod;
        this.transactionId = transactionId;
        this.paymentDate = LocalDate.now();
        this.paymentStatus = paymentStatus;
        this.currency = currency;
        this.remarks = remarks;
    }

    public void display() {
        System.out.println("\n=== PAYMENT DETAILS ===");
        System.out.println("Payment ID: " + id);
        System.out.println("Reservation ID: " + reservationId);
        System.out.println("Amount: $" + amount);
        System.out.println("Tax: $" + tax);
        System.out.println("Discount: $" + discount);
        System.out.println("Payment Method: " + paymentMethod);
        System.out.println("Transaction ID: " + transactionId);
        System.out.println("Payment Date: " + paymentDate);
        System.out.println("Payment Status: " + paymentStatus);
        System.out.println("Currency: " + currency);
        System.out.println("Remarks: " + remarks);
    }
}

/* ===================== CLASS 6 : STAFF ===================== */
class Staff extends BaseEntity {

    private String name;
    private String role;
    private String department;
    private String phone;
    private String email;
    private double salary;
    private int experience;
    private String shift;
    private String address;

    Staff(int id, String name, String role, String department,
          String phone, String email, double salary,
          int experience, String shift, String address) {

        super(id);
        this.name = name;
        this.role = role;
        this.department = department;
        this.phone = phone;
        this.email = email;
        this.salary = salary;
        this.experience = experience;
        this.shift = shift;
        this.address = address;
    }

    public void display() {
        System.out.println("\n=== STAFF DETAILS ===");
        System.out.println("Staff ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Role: " + role);
        System.out.println("Department: " + department);
        System.out.println("Phone: " + phone);
        System.out.println("Email: " + email);
        System.out.println("Salary: $" + salary);
        System.out.println("Experience: " + experience + " years");
        System.out.println("Shift: " + shift);
        System.out.println("Address: " + address);
    }
}

/* ===================== CLASS 7 : FEEDBACK ===================== */
class Feedback extends BaseEntity {

    private int customerId;
    private int rating;
    private String comment;
    private int serviceRating;
    private int cleanlinessRating;
    private int foodRating;
    private boolean published;
    private LocalDate feedbackDate;
    private String response;
    private String sentiment;

    Feedback(int id, int customerId, int rating, String comment,
             int serviceRating, int cleanlinessRating,
             int foodRating, boolean published,
             String response, String sentiment) {

        super(id);
        this.customerId = customerId;
        this.rating = rating;
        this.comment = comment;
        this.serviceRating = serviceRating;
        this.cleanlinessRating = cleanlinessRating;
        this.foodRating = foodRating;
        this.published = published;
        this.feedbackDate = LocalDate.now();
        this.response = response;
        this.sentiment = sentiment;
    }

    public void display() {
        System.out.println("\n=== FEEDBACK DETAILS ===");
        System.out.println("Feedback ID: " + id);
        System.out.println("Customer ID: " + customerId);
        System.out.println("Overall Rating: " + rating + "/5");
        System.out.println("Comment: " + comment);
        System.out.println("Service Rating: " + serviceRating + "/5");
        System.out.println("Cleanliness Rating: " + cleanlinessRating + "/5");
        System.out.println("Food Rating: " + foodRating + "/5");
        System.out.println("Published: " + (published ? "Yes" : "No"));
        System.out.println("Feedback Date: " + feedbackDate);
        System.out.println("Response: " + response);
        System.out.println("Sentiment: " + sentiment);
    }
}

/* ===================== CLASS 8 : DISCOUNT ===================== */
class Discount extends BaseEntity {

    private String discountType;
    private double percentage;
    private double maxAmount;
    private LocalDate startDate;
    private LocalDate endDate;
    private boolean active;
    private int usageLimit;
    private int usedCount;
    private String description;
    private String status;

    Discount(int id, String discountType, double percentage,
             double maxAmount, LocalDate startDate,
             LocalDate endDate, boolean active,
             int usageLimit, int usedCount,
             String description, String status) {

        super(id);
        this.discountType = discountType;
        this.percentage = percentage;
        this.maxAmount = maxAmount;
        this.startDate = startDate;
        this.endDate = endDate;
        this.active = active;
        this.usageLimit = usageLimit;
        this.usedCount = usedCount;
        this.description = description;
        this.status = status;
    }

    public void display() {
        System.out.println("\n=== DISCOUNT DETAILS ===");
        System.out.println("Discount ID: " + id);
        System.out.println("Discount Type: " + discountType);
        System.out.println("Percentage: " + percentage + "%");
        System.out.println("Maximum Amount: $" + maxAmount);
        System.out.println("Start Date: " + startDate);
        System.out.println("End Date: " + endDate);
        System.out.println("Active: " + (active ? "Yes" : "No"));
        System.out.println("Usage Limit: " + usageLimit);
        System.out.println("Used Count: " + usedCount);
        System.out.println("Description: " + description);
        System.out.println("Status: " + status);
    }
}

/* ===================== CLASS 9 : CANCELLATION ===================== */
class Cancellation extends BaseEntity {

    private int reservationId;
    private String reason;
    private double refundAmount;
    private double cancellationCharge;
    private LocalDate cancellationDate;
    private boolean approved;
    private String approvalStatus;
    private String remarks;
    private int processedBy;

    Cancellation(int id, int reservationId, String reason,
                 double refundAmount, double cancellationCharge,
                 boolean approved, String approvalStatus,
                 String remarks, int processedBy) {

        super(id);
        this.reservationId = reservationId;
        this.reason = reason;
        this.refundAmount = refundAmount;
        this.cancellationCharge = cancellationCharge;
        this.cancellationDate = LocalDate.now();
        this.approved = approved;
        this.approvalStatus = approvalStatus;
        this.remarks = remarks;
        this.processedBy = processedBy;
    }

    public void display() {
        System.out.println("\n=== CANCELLATION DETAILS ===");
        System.out.println("Cancellation ID: " + id);
        System.out.println("Reservation ID: " + reservationId);
        System.out.println("Reason: " + reason);
        System.out.println("Refund Amount: $" + refundAmount);
        System.out.println("Cancellation Charge: $" + cancellationCharge);
        System.out.println("Cancellation Date: " + cancellationDate);
        System.out.println("Approved: " + (approved ? "Yes" : "No"));
        System.out.println("Approval Status: " + approvalStatus);
        System.out.println("Remarks: " + remarks);
        System.out.println("Processed By Staff ID: " + processedBy);
    }
}

/* ===================== CLASS 10 : FLOOR ===================== */
class Floor extends BaseEntity {

    private int floorNumber;
    private int totalRooms;
    private String floorType;
    private String managerName;
    private boolean liftAvailable;
    private boolean fireSafety;
    private String cleaningStatus;
    private String maintenanceStatus;
    private String emergencyExit;
    private String remarks;

    Floor(int id, int floorNumber, int totalRooms,
          String floorType, String managerName,
          boolean liftAvailable, boolean fireSafety,
          String cleaningStatus, String maintenanceStatus,
          String emergencyExit, String remarks) {

        super(id);
        this.floorNumber = floorNumber;
        this.totalRooms = totalRooms;
        this.floorType = floorType;
        this.managerName = managerName;
        this.liftAvailable = liftAvailable;
        this.fireSafety = fireSafety;
        this.cleaningStatus = cleaningStatus;
        this.maintenanceStatus = maintenanceStatus;
        this.emergencyExit = emergencyExit;
        this.remarks = remarks;
    }

    public void display() {
        System.out.println("\n=== FLOOR DETAILS ===");
        System.out.println("Floor ID: " + id);
        System.out.println("Floor Number: " + floorNumber);
        System.out.println("Total Rooms: " + totalRooms);
        System.out.println("Floor Type: " + floorType);
        System.out.println("Manager Name: " + managerName);
        System.out.println("Lift Available: " + (liftAvailable ? "Yes" : "No"));
        System.out.println("Fire Safety: " + (fireSafety ? "Yes" : "No"));
        System.out.println("Cleaning Status: " + cleaningStatus);
        System.out.println("Maintenance Status: " + maintenanceStatus);
        System.out.println("Emergency Exit: " + emergencyExit);
        System.out.println("Remarks: " + remarks);
    }
}

/* ===================== MAIN CLASS ===================== */
public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("======================================");
        System.out.println("   HOTEL RESERVATION SYSTEM");
        System.out.println("======================================");
        System.out.println("\nEnter details for each entity:\n");
        
        System.out.println("=== HOTEL INFORMATION ===");
        System.out.print("Hotel ID: ");
        int hotelId = sc.nextInt();
        sc.nextLine(); // Consume newline
        System.out.print("Hotel Name: ");
        String hotelName = sc.nextLine();
        System.out.print("City: ");
        String city = sc.nextLine();
        System.out.print("State: ");
        String state = sc.nextLine();
        System.out.print("Country: ");
        String country = sc.nextLine();
        System.out.print("Phone: ");
        String phone = sc.nextLine();
        System.out.print("Email: ");
        String email = sc.nextLine();
        System.out.print("Hotel Type (e.g., 5-Star, Budget): ");
        String hotelType = sc.nextLine();
        System.out.print("Total Rooms: ");
        int totalRooms = sc.nextInt();
        System.out.print("Available Rooms: ");
        int availableRooms = sc.nextInt();
        System.out.print("Rating (0.0-5.0): ");
        double rating = sc.nextDouble();
        sc.nextLine();
        
        System.out.println("\n=== CUSTOMER INFORMATION ===");
        System.out.print("Customer ID: ");
        int customerId = sc.nextInt();
        sc.nextLine();
        System.out.print("Name: ");
        String custName = sc.nextLine();
        System.out.print("Age: ");
        int age = sc.nextInt();
        sc.nextLine();
        System.out.print("Gender: ");
        String gender = sc.nextLine();
        System.out.print("Phone: ");
        String custPhone = sc.nextLine();
        System.out.print("Email: ");
        String custEmail = sc.nextLine();
        System.out.print("City: ");
        String custCity = sc.nextLine();
        System.out.print("State: ");
        String custState = sc.nextLine();
        System.out.print("Nationality: ");
        String nationality = sc.nextLine();
        System.out.print("ID Proof: ");
        String idProof = sc.nextLine();
        
        System.out.println("\n=== ROOM INFORMATION ===");
        System.out.print("Room ID: ");
        int roomId = sc.nextInt();
        System.out.print("Room Number: ");
        int roomNumber = sc.nextInt();
        System.out.print("Floor Number: ");
        int floorNumber = sc.nextInt();
        System.out.print("Capacity: ");
        int capacity = sc.nextInt();
        sc.nextLine();
        System.out.print("Room Type (e.g., Deluxe, Standard): ");
        String roomType = sc.nextLine();
        System.out.print("Bed Type (e.g., King, Queen, Twin): ");
        String bedType = sc.nextLine();
        System.out.print("View (e.g., Sea, Garden, City): ");
        String view = sc.nextLine();
        System.out.print("Price per night: ");
        double price = sc.nextDouble();
        System.out.print("AC Available (true/false): ");
        boolean ac = sc.nextBoolean();
        System.out.print("WiFi Available (true/false): ");
        boolean wifi = sc.nextBoolean();
        sc.nextLine();
        System.out.print("Status (Available/Booked/Maintenance): ");
        String roomStatus = sc.nextLine();
        
        System.out.println("\n=== RESERVATION INFORMATION ===");
        System.out.print("Reservation ID: ");
        int reservationId = sc.nextInt();
        System.out.print("Customer ID for reservation: ");
        int resCustomerId = sc.nextInt();
        System.out.print("Room ID for reservation: ");
        int resRoomId = sc.nextInt();
        System.out.print("Check-In Date (YYYY-MM-DD): ");
        String checkInStr = sc.next();
        LocalDate checkInDate = LocalDate.parse(checkInStr);
        System.out.print("Check-Out Date (YYYY-MM-DD): ");
        String checkOutStr = sc.next();
        LocalDate checkOutDate = LocalDate.parse(checkOutStr);
        System.out.print("Number of Guests: ");
        int numberOfGuests = sc.nextInt();
        System.out.print("Total Amount: ");
        double totalAmount = sc.nextDouble();
        System.out.print("Advance Paid: ");
        double advancePaid = sc.nextDouble();
        sc.nextLine();
        System.out.print("Booking Status (Confirmed/Pending/Cancelled): ");
        String bookingStatus = sc.nextLine();
        System.out.print("Booking Source (Website/Phone/Agent): ");
        String bookingSource = sc.nextLine();
        
        System.out.println("\n=== PAYMENT INFORMATION ===");
        System.out.print("Payment ID: ");
        int paymentId = sc.nextInt();
        System.out.print("Reservation ID for payment: ");
        int payReservationId = sc.nextInt();
        System.out.print("Amount: ");
        double payAmount = sc.nextDouble();
        System.out.print("Tax: ");
        double tax = sc.nextDouble();
        System.out.print("Discount: ");
        double discountAmt = sc.nextDouble();
        sc.nextLine();
        System.out.print("Payment Method (Credit Card/Cash/Online): ");
        String paymentMethod = sc.nextLine();
        System.out.print("Transaction ID: ");
        String transactionId = sc.nextLine();
        System.out.print("Payment Status (Completed/Pending/Failed): ");
        String paymentStatus = sc.nextLine();
        System.out.print("Currency: ");
        String currency = sc.nextLine();
        System.out.print("Remarks: ");
        String remarks = sc.nextLine();
        
        System.out.println("\n=== STAFF INFORMATION ===");
        System.out.print("Staff ID: ");
        int staffId = sc.nextInt();
        sc.nextLine();
        System.out.print("Name: ");
        String staffName = sc.nextLine();
        System.out.print("Role: ");
        String role = sc.nextLine();
        System.out.print("Department: ");
        String department = sc.nextLine();
        System.out.print("Phone: ");
        String staffPhone = sc.nextLine();
        System.out.print("Email: ");
        String staffEmail = sc.nextLine();
        System.out.print("Salary: ");
        double salary = sc.nextDouble();
        System.out.print("Experience (years): ");
        int experience = sc.nextInt();
        sc.nextLine();
        System.out.print("Shift (Morning/Evening/Night): ");
        String shift = sc.nextLine();
        System.out.print("Address: ");
        String address = sc.nextLine();
        
        System.out.println("\n=== FEEDBACK INFORMATION ===");
        System.out.print("Feedback ID: ");
        int feedbackId = sc.nextInt();
        System.out.print("Customer ID for feedback: ");
        int feedbackCustomerId = sc.nextInt();
        System.out.print("Overall Rating (1-5): ");
        int overallRating = sc.nextInt();
        sc.nextLine();
        System.out.print("Comment: ");
        String comment = sc.nextLine();
        System.out.print("Service Rating (1-5): ");
        int serviceRating = sc.nextInt();
        System.out.print("Cleanliness Rating (1-5): ");
        int cleanlinessRating = sc.nextInt();
        System.out.print("Food Rating (1-5): ");
        int foodRating = sc.nextInt();
        System.out.print("Published (true/false): ");
        boolean published = sc.nextBoolean();
        sc.nextLine();
        System.out.print("Response: ");
        String response = sc.nextLine();
        System.out.print("Sentiment (Positive/Neutral/Negative): ");
        String sentiment = sc.nextLine();
        
        System.out.println("\n=== DISCOUNT INFORMATION ===");
        System.out.print("Discount ID: ");
        int discountId = sc.nextInt();
        sc.nextLine();
        System.out.print("Discount Type (Seasonal/Festival/Corporate): ");
        String discountType = sc.nextLine();
        System.out.print("Percentage: ");
        double percentage = sc.nextDouble();
        System.out.print("Maximum Amount: ");
        double maxAmount = sc.nextDouble();
        System.out.print("Start Date (YYYY-MM-DD): ");
        String startDateStr = sc.next();
        LocalDate startDate = LocalDate.parse(startDateStr);
        System.out.print("End Date (YYYY-MM-DD): ");
        String endDateStr = sc.next();
        LocalDate endDate = LocalDate.parse(endDateStr);
        System.out.print("Active (true/false): ");
        boolean active = sc.nextBoolean();
        System.out.print("Usage Limit: ");
        int usageLimit = sc.nextInt();
        System.out.print("Used Count: ");
        int usedCount = sc.nextInt();
        sc.nextLine();
        System.out.print("Description: ");
        String discountDesc = sc.nextLine();
        System.out.print("Status (Active/Expired): ");
        String discountStatus = sc.nextLine();
        
        System.out.println("\n=== CANCELLATION INFORMATION ===");
        System.out.print("Cancellation ID: ");
        int cancellationId = sc.nextInt();
        System.out.print("Reservation ID to cancel: ");
        int cancelReservationId = sc.nextInt();
        sc.nextLine();
        System.out.print("Cancellation Reason: ");
        String cancelReason = sc.nextLine();
        System.out.print("Refund Amount: ");
        double refundAmount = sc.nextDouble();
        System.out.print("Cancellation Charge: ");
        double cancellationCharge = sc.nextDouble();
        System.out.print("Approved (true/false): ");
        boolean approved = sc.nextBoolean();
        sc.nextLine();
        System.out.print("Approval Status: ");
        String approvalStatus = sc.nextLine();
        System.out.print("Remarks: ");
        String cancelRemarks = sc.nextLine();
        System.out.print("Processed By Staff ID: ");
        int processedBy = sc.nextInt();
        sc.nextLine();
        
        System.out.println("\n=== FLOOR INFORMATION ===");
        System.out.print("Floor ID: ");
        int floorId = sc.nextInt();
        System.out.print("Floor Number: ");
        int floorNum = sc.nextInt();
        System.out.print("Total Rooms on Floor: ");
        int floorTotalRooms = sc.nextInt();
        sc.nextLine();
        System.out.print("Floor Type (Business/Luxury/Standard): ");
        String floorType = sc.nextLine();
        System.out.print("Manager Name: ");
        String managerName = sc.nextLine();
        System.out.print("Lift Available (true/false): ");
        boolean liftAvailable = sc.nextBoolean();
        System.out.print("Fire Safety (true/false): ");
        boolean fireSafety = sc.nextBoolean();
        sc.nextLine();
        System.out.print("Cleaning Status: ");
        String cleaningStatus = sc.nextLine();
        System.out.print("Maintenance Status: ");
        String maintenanceStatus = sc.nextLine();
        System.out.print("Emergency Exit Location: ");
        String emergencyExit = sc.nextLine();
        System.out.print("Remarks: ");
        String floorRemarks = sc.nextLine();
        
        // Create objects with user input
        Hotel hotel = new Hotel(hotelId, hotelName, city, state, country,
                phone, email, hotelType, totalRooms, availableRooms, rating);
        
        Customer customer = new Customer(customerId, custName, age, gender,
                custPhone, custEmail, custCity, custState, nationality, idProof);
        
        Room room = new Room(roomId, roomNumber, floorNumber, capacity,
                roomType, bedType, view, price, ac, wifi, roomStatus);
        
        Reservation reservation = new Reservation(reservationId, resCustomerId, resRoomId,
                checkInDate, checkOutDate, numberOfGuests, totalAmount,
                advancePaid, bookingStatus, bookingSource);
        
        Payment payment = new Payment(paymentId, payReservationId, payAmount,
                tax, discountAmt, paymentMethod, transactionId,
                paymentStatus, currency, remarks);
        
        Staff staff = new Staff(staffId, staffName, role, department,
                staffPhone, staffEmail, salary, experience, shift, address);
        
        Feedback feedback = new Feedback(feedbackId, feedbackCustomerId, overallRating, comment,
                serviceRating, cleanlinessRating, foodRating, published,
                response, sentiment);
        
        Discount discount = new Discount(discountId, discountType, percentage,
                maxAmount, startDate, endDate, active,
                usageLimit, usedCount, discountDesc, discountStatus);
        
        Cancellation cancellation = new Cancellation(cancellationId, cancelReservationId, cancelReason,
                refundAmount, cancellationCharge, approved, approvalStatus,
                cancelRemarks, processedBy);
        
        Floor floor = new Floor(floorId, floorNum, floorTotalRooms,
                floorType, managerName, liftAvailable, fireSafety,
                cleaningStatus, maintenanceStatus, emergencyExit, floorRemarks);
        
        // Display all entered information
        System.out.println("\n\n======================================");
        System.out.println("       ENTERED INFORMATION");
        System.out.println("======================================");
        
        hotel.display();
        customer.display();
        room.display();
        reservation.display();
        payment.display();
        staff.display();
        feedback.display();
        discount.display();
        cancellation.display();
        floor.display();
        
        System.out.println("\n======================================");
        System.out.println("      ALL DATA ENTERED SUCCESSFULLY!");
        System.out.println("======================================");
        
        sc.close();
    }
}