public class TestResult {

    private LabTest test;
    private double value;
    private String interpret;

    public TestResult(LabTest test, double value, char sex) { // Stores Test, Value and evaluate Sex
        this.test = test;
        this.value = value;
        evaluate(sex);
    }

    private void evaluate(char sex){ // Checks value and uses reference range to check if High, Low or Normal
        double min = test.getReferenceRange().getMin(sex);
        double max = test.getReferenceRange().getMax(sex);

        if (value < min) {
            interpret = "LOW";
        } else if (value > max) {
            interpret = "HIGH";
        } else {
            interpret = "NORMAL";
        }
    }

    public void display(char sex){ // Prints the result
        System.out.println("Test: " + test.getTestName());
        System.out.println("Value: " + value + " " + test.getUnit());
        System.out.println("Reference Range: " + test.getReferenceRange().getMin(sex) + " - " + test.getReferenceRange().getMax(sex));
        System.out.println("Interpretation: " + interpret);
        System.out.println("-----------------------");
        System.out.println("");
        }
    }
        
    
