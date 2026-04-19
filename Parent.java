class Parent {
    protected String patientName;
    protected String sex = "";
    protected static double finalTotal = 0;

    public Parent(String patientName) {
        this.patientName = patientName;
    }

    public void assignSex(String sex) {
        this.sex = sex;
    }

    public void patientHeader() {
        System.out.println("Patient: " + patientName);
        System.out.println("Sex: " + sex);
        System.out.println("-------------------------------------------");
    }


}