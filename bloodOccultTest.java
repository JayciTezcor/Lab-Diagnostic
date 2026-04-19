import java.util.Scanner;

class occultTest extends Parent {
    private int result;
    private boolean active = false;
    public occultTest(String name) { super(name); }
    public void runEntry() {
        this.active = true;
        finalTotal += 300.00;
        System.out.print("Enter Occult Blood Result (1.Pos 0.Neg): ");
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
            System.out.println("FECAL OCCULT BLOOD TEST RESULTS");
            System.out.println("Status        : " + finalResult);
        }
    }
}