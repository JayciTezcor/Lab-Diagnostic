import java.util.Scanner;

class clinicalPanels extends Parent {
    private boolean[] selection = new boolean[16];
    private double[] data = new double[16];
    private String[] names = {
        "FBS", "RBS", "Total Cholesterol", "HDL", "LDL", "Triglycerides",
        "Creatinine", "Uric Acid", "BUN", "AST/SGOT", "ALT/SGPT",
        "Sodium", "Potassium", "Chloride", "TCalcium", "iCalcium"
    };

    public clinicalPanels(String patientName) { super(patientName); }

    public void selectSubTests() {
        Scanner sc = new Scanner(System.in);
        System.out.println("-------------------------------------------");
        System.out.println("CLINICAL CHEMISTRY - TEST SELECTION");
        System.out.println("(Enter 1 for Yes, 0 for No)");
        System.out.println("-------------------------------------------");
        for (int i = 0; i < names.length; i++) {
            System.out.print("Include " + names[i] + "? ");
            if (sc.nextInt() == 1) {
                selection[i] = true;
                finalTotal += 150.00;
            }
        }
    }

    public void enterData() {
        Scanner sc = new Scanner(System.in);
        System.out.println("\n--- DATA ENTRY: CLINICAL CHEMISTRY ---");
        for (int i = 0; i < names.length; i++) {
            if (selection[i]) {
                System.out.print("Enter " + names[i] + " result: ");
                data[i] = sc.nextDouble();
            }
        }
    }

    public void printResults() {
        if (finalTotal == 0) return;
        System.out.println("\n[ CLINICAL CHEMISTRY RESULTS ]");
        
        if (selection[0]) System.out.println("FBS: " + data[0] + " | Ref: 74-100 | Result: " + ((data[0] < 74) ? "LOW" : (data[0] > 100) ? "HIGH" : "NORMAL"));
        if (selection[1]) System.out.println("RBS: " + data[1] + " | Ref: 70-140 | Result: " + ((data[1] < 70) ? "LOW" : (data[1] > 140) ? "HIGH" : "NORMAL"));
        if (selection[2]) System.out.println("Cholesterol: " + data[2] + " | Ref: 150-200 | Result: " + ((data[2] < 150) ? "LOW" : (data[2] > 200) ? "HIGH" : "NORMAL"));
        
        if (selection[3]) {
            String ref = (sex.equals("MALE")) ? "35.0-80.0" : "42.0-88.0";
            String res = (sex.equals("MALE")) ? ((data[3] < 35) ? "LOW" : (data[3] > 80) ? "HIGH" : "NORMAL") : ((data[3] < 42) ? "LOW" : (data[3] > 88) ? "HIGH" : "NORMAL");
            System.out.println("HDL: " + data[3] + " | Ref: " + ref + " | Result: " + res);
        }
        
        if (selection[4]) System.out.println("LDL: " + data[4] + " | Ref: 50-130 | Result: " + ((data[4] < 50) ? "LOW" : (data[4] > 130) ? "HIGH" : "NORMAL"));
        
        if (selection[5]) {
            String ref = (sex.equals("MALE")) ? "60-165" : "40-140";
            String res = (sex.equals("MALE")) ? ((data[5] < 60) ? "LOW" : (data[5] > 165) ? "HIGH" : "NORMAL") : ((data[5] < 40) ? "LOW" : (data[5] > 140) ? "HIGH" : "NORMAL");
            System.out.println("Triglycerides: " + data[5] + " | Ref: " + ref + " | Result: " + res);
        }

        if (selection[6]) {
            String ref = (sex.equals("MALE")) ? "0.9-1.3" : "0.6-1.2";
            String res = (sex.equals("MALE")) ? ((data[6] < 0.9) ? "LOW" : (data[6] > 1.3) ? "HIGH" : "NORMAL") : ((data[6] < 0.6) ? "LOW" : (data[6] > 1.2) ? "HIGH" : "NORMAL");
            System.out.println("Creatinine: " + data[6] + " | Ref: " + ref + " | Result: " + res);
        }

        if (selection[7]) {
            String ref = (sex.equals("MALE")) ? "3.5-7.2" : "2.6-6.0";
            String res = (sex.equals("MALE")) ? ((data[7] < 3.5) ? "LOW" : (data[7] > 7.2) ? "HIGH" : "NORMAL") : ((data[7] < 2.6) ? "LOW" : (data[7] > 6.0) ? "HIGH" : "NORMAL");
            System.out.println("Uric Acid: " + data[7] + " | Ref: " + ref + " | Result: " + res);
        }

        if (selection[8]) System.out.println("BUN: " + data[8] + " | Ref: 6.0-20.0 | Result: " + ((data[8] < 6.0) ? "LOW" : (data[8] > 20.0) ? "HIGH" : "NORMAL"));
        if (selection[9]) System.out.println("AST/SGOT: " + data[9] + " | Ref: < 46 | Result: " + ((data[9] > 46) ? "HIGH" : "NORMAL"));
        if (selection[10]) System.out.println("ALT/SGPT: " + data[10] + " | Ref: < 49 | Result: " + ((data[10] > 49) ? "HIGH" : "NORMAL"));
        if (selection[11]) System.out.println("Sodium: " + data[11] + " | Ref: 135-145 | Result: " + ((data[11] < 135) ? "LOW" : (data[11] > 145) ? "HIGH" : "NORMAL"));
        if (selection[12]) System.out.println("Potassium: " + data[12] + " | Ref: 3.5-5.0 | Result: " + ((data[12] < 3.5) ? "LOW" : (data[12] > 5.0) ? "HIGH" : "NORMAL"));
        if (selection[13]) System.out.println("Chloride: " + data[13] + " | Ref: 96-110 | Result: " + ((data[13] < 96) ? "LOW" : (data[13] > 110) ? "HIGH" : "NORMAL"));
        if (selection[14]) System.out.println("TCalcium: " + data[14] + " | Ref: 8.6-10.28 | Result: " + ((data[14] < 8.6) ? "LOW" : (data[14] > 10.28) ? "HIGH" : "NORMAL"));
        if (selection[15]) System.out.println("iCalcium: " + data[15] + " | Ref: 4.4-5.2 | Result: " + ((data[15] < 4.4) ? "LOW" : (data[15] > 5.2) ? "HIGH" : "NORMAL"));
    }
}