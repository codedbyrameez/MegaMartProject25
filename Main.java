import java.util.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;


    public class Main {
        private static int receiptCounter = 1000; // starting from 1000

        public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Sections
        ArrayList<Items> bathroom = new ArrayList<>();
        bathroom.add(new Bathroom("Toothpaste (Colgate 100g)", 2.50));
        bathroom.add(new Bathroom("Shampoo (Head & Shoulders 200ml)", 5.75));
        bathroom.add(new Bathroom("Soap (Dove 4-pack)", 3.99));
        bathroom.add(new Bathroom("Towel", 7.80));
        bathroom.add(new Bathroom("Body Wash (Nivea 250ml)", 6.25));

        ArrayList<Items> kitchen = new ArrayList<>();
        kitchen.add(new Kitchen("Frying Pan", 15.99));
        kitchen.add(new Kitchen("Pressure Cooker", 45.50));
        kitchen.add(new Kitchen("Knife Set (5 pcs)", 22.75));
        kitchen.add(new Kitchen("Dinner Plate Set (6 pcs)", 18.20));
        kitchen.add(new Kitchen("Blender", 39.99));

        ArrayList<Items> snacks = new ArrayList<>();
        snacks.add(new Snacks("Lays Classic", 1.50));
        snacks.add(new Snacks("Doritos Nacho Cheese", 2.00));
        snacks.add(new Snacks("Pringles Original", 2.75));
        snacks.add(new Snacks("Cheetos Crunchy", 1.80));
        snacks.add(new Snacks("Ruffles Sour Cream & Onion", 2.10));

        // Cart
        ArrayList<Items> cart = new ArrayList<>();
        boolean shopping = true;

        do {
            System.out.println("\n=== Sections ===");
            System.out.println("1. Kitchen\n2. Bathroom\n3. Snacks\n4. Exit & Checkout");
            System.out.print("Choose a section: ");
            int choice = scanner.nextInt();

            ArrayList<Items> selectedSection = null;

            switch (choice) {
                case 1: selectedSection = kitchen; break;
                case 2: selectedSection = bathroom; break;
                case 3: selectedSection = snacks; break;
                case 4: shopping = false; continue; // exit loop
                default:
                    System.out.println("Invalid choice!");
                    continue;
            }

            // Print section items
            System.out.println("\nAvailable items:");
            for (int i = 0; i < selectedSection.size(); i++) {
                System.out.println((i + 1) + ". " + selectedSection.get(i));
            }
            System.out.print("Enter item number to add to cart (0 to go back): ");
            int itemChoice = scanner.nextInt();

            if (itemChoice > 0 && itemChoice <= selectedSection.size()) {
                cart.add(selectedSection.get(itemChoice - 1));
                System.out.println(selectedSection.get(itemChoice - 1).getName() + " added to cart.");
            }
        } while (shopping);

        // Checkout
        double total = 0;
        System.out.println("\n=== Your Cart ===");
        for (Items item : cart) {
            System.out.println(item);
            total += item.getPrice();
        }
        System.out.printf("Total: $%.2f\n", total);

        // Payment
        System.out.println("\nPayment Options:\n1. Card\n2. Cash");
        System.out.print("Choose payment method: ");
        int paymentChoice = scanner.nextInt();

        if (paymentChoice == 1) { // Card
            System.out.print("Enter 4-digit PIN: ");
            String pin = scanner.next();
            while (pin.length() != 4 || !pin.matches("\\d+")) {
                System.out.print("Invalid PIN! Enter 4-digit PIN: ");
                pin = scanner.next();
            }

            double enteredAmount;
            do {
                System.out.printf("Enter exact total amount ($%.2f): ", total);
                enteredAmount = scanner.nextDouble();
                if (Math.abs(enteredAmount - total) > 0.001) {
                    System.out.println("Amount does not match total! Try again.");
                }
            } while (Math.abs(enteredAmount - total) > 0.001);

            printReceipt(cart, total, "Card");

        } else if (paymentChoice == 2) { // Cash
            double cashPaid;
            do {
                System.out.printf("Enter cash amount (Total: $%.2f): ", total);
                cashPaid = scanner.nextDouble();
                if (cashPaid < total) {
                    System.out.println("Invalid amount! Not enough to cover total.");
                }
            } while (cashPaid < total);

            double change = cashPaid - total;
            System.out.printf("Change returned: $%.2f\n", change);

            printReceipt(cart, total, "Cash");

        } else {
            System.out.println("Invalid payment option!");
        }
    }

    // Receipt method
    // Receipt method
    public static void printReceipt(ArrayList<Items> cart, double total, String paymentMethod) {
        receiptCounter++; // increment for each new receipt
        System.out.println("\n======= RECEIPT =======");
        System.out.println("Receipt No: #" + receiptCounter);

        for (Items item : cart) {
            System.out.println(item);
        }
        System.out.printf("Total: $%.2f\n", total);
        System.out.println("Payment Method: " + paymentMethod);
        System.out.println("Cashier: Rameez");

        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter format = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        System.out.println("Date & Time: " + now.format(format));

        System.out.println("Thank you for shopping! Goodbye.");
        System.out.println("=======================");
    }

    }
