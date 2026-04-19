import java.util.Scanner;

class sugarTest extends Parent {
    private String color;
    private String result;
    private String sign;
    private boolean active = false;

    public sugarTest(String name) { 
        super(name); 
    }

    public void runEntry() {
        this.active = true;
        finalTotal += 275.00; 

        System.out.print("Enter Benedict's Color (Blue/Green/Yellow/Brick): ");
        this.color = new Scanner(System.in).nextLine().toLowerCase();

        if (color.equals("blue")) {
            result = "Negative";
            sign = "(-)";
        } else if (color.equals("green")) {
            result = "Trace";
            sign = "(+)";
        } else if (color.equals("yellow")) {
            result = "Moderate";
            sign = "(++)";
        } else if (color.equals("brick") || color.equals("red")) {
            result = "High";
            sign = "(++++)";
        } else {
            result = "Invalid";
            sign = "n/a";
        }
    }

    public void printResults() {
        if (active) {
            System.out.println("-------------------------------------------");
            System.out.println("BENEDICT'S SUGAR TEST RESULTS");
            System.out.println("Color Observed: " + color.toUpperCase());
            System.out.println("Interpretation: " + result.toUpperCase());
            System.out.println("Clinical Sign : " + sign);
        }
    }
}