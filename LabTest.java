public class LabTest{

    private String testName;
    private String unit;
    private ReferenceRange referenceRange;

    public LabTest() {
    }

    public String getTestName() {
        return testName;
    }
    public void setTestName(String testName) {
        this.testName = testName;
    }

    public String getUnit(){
        return unit;
    }
    public void setUnit(String unit) {
        this.unit = unit;
    }

    public ReferenceRange getReferenceRange() {
        return referenceRange;
    }
    public void setReferenceRange(ReferenceRange referenceRange) {
        this.referenceRange = referenceRange;
    }
}