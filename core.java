import java.util.ArrayList;
import java.util.Scanner;

/**
 * Project: Smart Billing System
 * Developer: Darshu
 * Logic: 6 Coupons + Dynamic GST Slabs (7% and 14%)
 */

// Product class to store individual item details
class Product {
    String name;
    int quantity;
    double rate;
    double amount;

    public Product(String name, int quantity, double rate) {
        this.name = name;
        this.quantity = quantity;
        this.rate = rate;
        this.amount = quantity * rate;
    }
}

public class BillingSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // --- SECTION 1: SHOP CUSTOMIZATION ---
        System.out.println("=== SHOP DETAILS SETUP ===");
        System.out.print("Enter Shop Name: ");
        String shopName = sc.nextLine();
        System.out.print("Enter Shop Address: ");
        String shopAddress = sc.nextLine();
        System.out.print("Enter GST Number: ");
        String shopGst = sc.nextLine();
        System.out.print("Enter Phone Number: ");
        String shopPhone = sc.nextLine();

        // --- SECTION 2: CUSTOMER DETAILS ---
        System.out.println("\n=== CUSTOMER DETAILS ===");
        System.out.print("Customer Name: ");
        String customerName = sc.nextLine();
        System.out.print("Bill Date (DD/MM/YYYY): ");
        String billDate = sc.nextLine();

        // --- SECTION 3: PRODUCT INPUT ---
        ArrayList<Product> products = new ArrayList<>();
        System.out.print("\nHow many products to add? ");
        int n = sc.nextInt();
        
        double subtotal = 0;

        for (int i = 0; i < n; i++) {
            System.out.println("\nItem " + (i + 1) + ":");
            sc.nextLine(); // Clear scanner buffer
            System.out.print("Product Name: ");
            String pName = sc.nextLine();
            System.out.print("Quantity: ");
            int qty = sc.nextInt();
            System.out.print("Rate: ");
            double rate = sc.nextDouble();

            Product p = new Product(pName, qty, rate);
            products.add(p);
            subtotal += p.amount;
        }

        // --- SECTION 4: COUPON & USER STATUS ---
        System.out.println("\n=== COUPON & OFFERS ===");
        System.out.print("Enter Coupon Code (or 'NONE'): ");
        String coupon = sc.next().toUpperCase();
        
        System.out.print("Is this a New User? (true/false): ");
        boolean isNewUser = sc.nextBoolean();
        
        System.out.print("Is this a Student? (true/false): ");
        boolean isStudent = sc.nextBoolean();

        double discount = 0;
        String couponStatus = "No Coupon Applied";

        // --- 6 COUPON LOGIC IMPLEMENTATION ---
        if (coupon.equals("#NEWUSER2025")) {
            if (isNewUser && subtotal >= 700) {
                discount = subtotal * 0.30; // 30% OFF
                couponStatus = "Applied: #NEWUSER2025 (30% OFF)";
            } else {
                couponStatus = "Rejected: Needs New User & Min Bill Rs.700";
            }
        } 
        else if (coupon.equals("#NEWYEAR2026")) {
            discount = 50; // Flat 50
            couponStatus = "Applied: #NEWYEAR2026 (Flat Rs.50 OFF)";
        } 
        else if (coupon.equals("#SMARTBILL100")) {
            if (subtotal >= 1000) {
                discount = 100;
                couponStatus = "Applied: #SMARTBILL100 (Rs.100 OFF)";
            } else {
                couponStatus = "Rejected: Min Bill Rs.1000 Required";
            }
        } 
        else if (coupon.equals("#MIN500")) {
            if (subtotal >= 500) {
                discount = 50;
                couponStatus = "Applied: #MIN500 (Rs.50 OFF)";
            } else {
                couponStatus = "Rejected: Min Bill Rs.500 Required";
            }
        } 
        else if (coupon.equals("#STUDENT150")) {
            if (isStudent && subtotal >= 1200) {
                discount = 150;
                couponStatus = "Applied: #STUDENT150 (Rs.150 OFF)";
            } else {
                couponStatus = "Rejected: Needs Student Status & Min Bill Rs.1200";
            }
        } 
        else if (coupon.equals("#MEGABILL15")) {
            if (subtotal >= 2000) {
                discount = subtotal * 0.15;
                if (discount > 300) discount = 300; // Cap at Rs.300
                couponStatus = "Applied: #MEGABILL15 (15% OFF, Max 300)";
            } else {
                couponStatus = "Rejected: Min Bill Rs.2000 Required";
            }
        }

        // --- SECTION 5: FINAL CALCULATIONS & GST ---
        double taxableAmount = subtotal - discount;
        
        // Rule: Subtotal < 1000 -> 7% GST, Subtotal >= 1000 -> 14% GST
        double gstRate = (taxableAmount < 1000) ? 0.07 : 0.14;
        double gstAmount = taxableAmount * gstRate;
        double grandTotal = taxableAmount + gstAmount;

        // --- SECTION 6: PRINTING THE FINAL BILL ---
        System.out.println("\n\n" + "=".repeat(45));
        System.out.println("            " + shopName.toUpperCase());
        System.out.println("      " + shopAddress);
        System.out.println("   Phone: " + shopPhone + " | GST: " + shopGst);
        System.out.println("=".repeat(45));
        System.out.println("Customer: " + customerName);
        System.out.println("Date:     " + billDate);
        System.out.println("-".repeat(45));
        System.out.printf("%-20s %-5s %-8s %-10s\n", "Product", "Qty", "Rate", "Amount");
        System.out.println("-".repeat(45));

        for (Product p : products) {
            System.out.printf("%-20s %-5d %-8.2f %-10.2f\n", p.name, p.quantity, p.rate, p.amount);
        }

        System.out.println("-".repeat(45));
        System.out.printf("Subtotal:                        Rs. %10.2f\n", subtotal);
        System.out.println("Coupon Status: " + couponStatus);
        System.out.printf("Discount:                       -Rs. %10.2f\n", discount);
        System.out.println("-".repeat(45));
        System.out.printf("Taxable Amount:                  Rs. %10.2f\n", taxableAmount);
        System.out.printf("GST (%.0f%%):                        Rs. %10.2f\n", (gstRate * 100), gstAmount);
        System.out.println("=".repeat(45));
        System.out.printf("GRAND TOTAL:                     Rs. %10.2f\n", grandTotal);
        System.out.println("=".repeat(45));
        System.out.println("        THANK YOU FOR SHOPPING!        ");
        
        sc.close();
    } 
}