import java.util.*;

public class LabTester {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        //  Collect patient info
        Patient patient = new Patient();
        System.out.println("");
        System.out.println("----------------------------------");
        System.out.println("CLINICAL CHEMISTRY TEST");
        System.out.println("----------------------------------");

        System.out.print("Enter Name: ");
        patient.setName(scanner.nextLine());

        System.out.print("Enter Age: ");
        patient.setAge(scanner.nextInt());
        scanner.nextLine();

        char sex; // Only accepts M or F
        do {
        System.out.print("Enter Sex (M/F): ");
        sex = scanner.nextLine().toUpperCase().charAt(0);
        } while (sex != 'M' && sex != 'F');
        patient.setSex(sex);

        // Define all tests
        List<LabTest> allTests = new ArrayList<>();
        allTests.add(createFBS());
        allTests.add(createRBS());
        allTests.add(createTotalCholesterol());
        allTests.add(createHDL());
        allTests.add(createLDL());
        allTests.add(createTriglycerides());
        allTests.add(createCreatinine());
        allTests.add(createUricAcid());
        allTests.add(createBUN());
        allTests.add(createAST());
        allTests.add(createALT());
        allTests.add(createSodium());
        allTests.add(createPotassium());
        allTests.add(createChloride());
        allTests.add(createTotalCalcium());
        allTests.add(createIonizedCalcium());

        // Display available tests
        System.out.println("\nAvailable Tests:");
        for (int i = 0; i < allTests.size(); i++) {
        System.out.println((i + 1) + ". " + allTests.get(i).getTestName());
        }
        
        // Ask the user to select which tests to perform
        System.out.println("Enter test numbers separated by commas (e.g., 1,3,5):");
        String input = scanner.nextLine();
        String[] selections = input.split(",");

        List<TestResult> results = new ArrayList<>();

        // This converts selected test numbers into LabTest objects
        for (String s : selections) {
        int index = Integer.parseInt(s.trim()) - 1; // used to convert to zero int index
        LabTest test = allTests.get(index);

        System.out.print("Enter value for " + test.getTestName() + " (" + test.getUnit() + "): ");
        double value = scanner.nextDouble();

        TestResult result = new TestResult(test, value, patient.getSex());
        results.add(result);
        }

        scanner.close(); // Close scanner to prevent resource leak

        // Display patient info
        System.out.println("\n===============================");
        System.out.println("PATIENT INFORMATION");
        System.out.println("Name: " + patient.getName());
        System.out.println("Age: " + patient.getAge());
        System.out.println("Sex: " + patient.getSex());
        System.out.println("===============================");
        // Display test results
        System.out.println("TEST RESULTS:");
        System.out.println("");
        for (TestResult r : results) {
        r.display(patient.getSex());
        }
    }

    //  Test Creators methods for creating Labtest objects
    public static LabTest createFBS() {
        LabTest t = new LabTest();
        t.setTestName("Fasting Blood Sugar");
        t.setUnit("mg/dL");
        t.setReferenceRange(new ReferenceRange(74, 100));
        return t;
    }

    public static LabTest createRBS() {
        LabTest t = new LabTest();
        t.setTestName("Random Blood Sugar");
        t.setUnit("mg/dL");
        t.setReferenceRange(new ReferenceRange(70, 140));
        return t;
    }

    public static LabTest createTotalCholesterol() {
        LabTest t = new LabTest();
        t.setTestName("Total Cholesterol");
        t.setUnit("mg/dL");
        t.setReferenceRange(new ReferenceRange(150, 200));
        return t;
    }

    public static LabTest createHDL() {
        LabTest t = new LabTest();
        t.setTestName("HDL");
        t.setUnit("mg/dL");
        t.setReferenceRange(new ReferenceRange(35, 80, 42, 88)); // M/F
        return t;
    }

    public static LabTest createLDL() {
        LabTest t = new LabTest();
        t.setTestName("LDL");
        t.setUnit("mg/dL");
        t.setReferenceRange(new ReferenceRange(50, 130));
        return t;
    }

    public static LabTest createTriglycerides() {
        LabTest t = new LabTest();
        t.setTestName("Triglycerides");
        t.setUnit("mg/dL");
        t.setReferenceRange(new ReferenceRange(60, 165, 40, 140)); // M/F
        return t;
    }

    public static LabTest createCreatinine() {
        LabTest t = new LabTest();
        t.setTestName("Creatinine");
        t.setUnit("mg/dL");
        t.setReferenceRange(new ReferenceRange(0.9, 1.3, 0.6, 1.2)); // M/F
        return t;
    }

    public static LabTest createUricAcid() {
        LabTest t = new LabTest();
        t.setTestName("Uric Acid");
        t.setUnit("mg/dL");
        t.setReferenceRange(new ReferenceRange(3.5, 7.2, 2.6, 6.0)); // M/F
        return t;
    }

    public static LabTest createBUN() {
        LabTest t = new LabTest();
        t.setTestName("BUN");
        t.setUnit("mg/dL");
        t.setReferenceRange(new ReferenceRange(6.0, 20.0));
        return t;
    }

    public static LabTest createAST() {
        LabTest t = new LabTest();
        t.setTestName("AST / SGOT");
        t.setUnit("U/L");
        t.setReferenceRange(new ReferenceRange(0, 46));
        return t;
    }

    public static LabTest createALT() {
        LabTest t = new LabTest();
        t.setTestName("ALT / SGPT");
        t.setUnit("U/L");
        t.setReferenceRange(new ReferenceRange(0, 49));
        return t;
    }

    public static LabTest createSodium() {
        LabTest t = new LabTest();
        t.setTestName("Sodium");
        t.setUnit("mEq/L");
        t.setReferenceRange(new ReferenceRange(135, 145));
        return t;
    }

    public static LabTest createPotassium() {
        LabTest t = new LabTest();
        t.setTestName("Potassium");
        t.setUnit("mEq/L");
        t.setReferenceRange(new ReferenceRange(3.5, 5.0));
        return t;
    }

    public static LabTest createChloride() {
        LabTest t = new LabTest();
        t.setTestName("Chloride");
        t.setUnit("mEq/L");
        t.setReferenceRange(new ReferenceRange(96, 110));
        return t;
    }

    public static LabTest createTotalCalcium() {
        LabTest t = new LabTest();
        t.setTestName("Total Calcium");
        t.setUnit("mg/dL");
        t.setReferenceRange(new ReferenceRange(8.6, 10.28));
        return t;
    }

    public static LabTest createIonizedCalcium() {
        LabTest t = new LabTest();
        t.setTestName("Ionized Calcium");
        t.setUnit("mg/dL");
        t.setReferenceRange(new ReferenceRange(4.4, 5.2));
        return t;
    }
}
