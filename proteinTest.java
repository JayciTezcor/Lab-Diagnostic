import java.util.Scanner;

class proteinTest extends Parent {
    private int result;
    private boolean active = false;
    public proteinTest(String name) { super(name); }
    public void runEntry() {
        this.active = true;
        finalTotal += 200.00;
        System.out.print("Enter Protein Test Result (1.Pos 0.Neg): ");
        this.result = new Scanner(System.in).nextInt();
    }
    public void printResults() {
        String finalResult;
        if (result == 1) {
            finalResult = "POSITIVE";
        } else {
            finalResult = "NEGATIVE";
        }

        if (active) {
            System.out.println("-------------------------------------------");
            System.out.println("PROTEIN BIURET TEST RESULTS");
            System.out.println("Observation : " + finalResult);
            System.out.println("Method      : BIURET COLORIMETRIC");
            System.out.println("-------------------------------------------");
        }
    }
}