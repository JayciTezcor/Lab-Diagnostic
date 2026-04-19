import java.util.Scanner;

class billingSys {
    private String name;
    public billingSys(String name) { this.name = name; }
    public void printReceipt(double total) {
        System.out.println("===========================================");
        System.out.println("             OFFICIAL RECEIPT");
        System.out.println("===========================================");
        System.out.println();
        System.out.println("Patient: " + name);
        System.out.println("Total Bill: PHP " + total);
    
        System.out.println("===========================================");
    }
}