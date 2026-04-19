import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("===========================================");
        System.out.println("        CORTEZ LABORATORY CORPPORATION");
        System.out.println("===========================================");
        System.out.print("Enter Patient Name: ");
        String name = sc.nextLine();
        System.out.print("Select Sex (1.MALE 2.FEMALE): ");
        String finalSex = (sc.nextLine().equals("1")) ? "MALE" : "FEMALE";

        System.out.println("\nCHOOSE TEST CATEGORIES (1 for Yes, 0 for No)");
        System.out.println("-------------------------------------------");
        System.out.print("Include Clinical Chemistry? "); boolean doChem = sc.nextInt() == 1;
        System.out.print("Include Occult Blood? ");       boolean doFecal = sc.nextInt() == 1;
        System.out.print("Include Protein Test? ");       boolean doProt = sc.nextInt() == 1;
        System.out.print("Include Benedict's Test? ");    boolean doSugar = sc.nextInt() == 1;


        clinicalPanels cp = new clinicalPanels(name);
        occultTest ot = new occultTest(name);
        proteinTest pt = new proteinTest(name);
        sugarTest st = new sugarTest(name);
        cp.assignSex(finalSex);

        if (doChem) cp.selectSubTests();

  

        if (doChem) cp.enterData();
        if (doFecal) ot.runEntry();
        if (doProt) pt.runEntry();
        if (doSugar) st.runEntry();

        System.out.println("===========================================");
        System.out.println("               FINAL LAB RESULT");
        System.out.println("===========================================");
        cp.printResults();
        ot.printResults();
        pt.printResults();
        st.printResults();
        
        Parent p = new Parent(name);
       

     
        if (Parent.finalTotal > 0) {
            billingSys bill = new billingSys(name);
            bill.printReceipt(Parent.finalTotal);
        }
    }
}