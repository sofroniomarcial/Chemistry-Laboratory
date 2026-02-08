public class ReferenceRange {

    private double maleMin;
    private double maleMax;
    private double femaleMin;
    private double femaleMax;
    private boolean genderSpecific;

    public ReferenceRange(double min, double max) { // Non Specific Gender range
        this.maleMin = min;
        this.maleMax = max;
        this.femaleMin = min;
        this.femaleMax = max;
        this.genderSpecific = false;
    }

    public ReferenceRange(double maleMin, double maleMax, double femaleMin, double femaleMax) { // Specefic Gender range
        this.maleMin = maleMin;
        this.maleMax = maleMax;
        this.femaleMin = femaleMin;
        this.femaleMax = femaleMax;
        this.genderSpecific = true;
    }

    public double getMin(char sex) { //Ternary to choose if male/female range
        return sex == 'M' ? maleMin : femaleMin;
    }
    public double getMax(char sex) {
        return sex == 'M' ? maleMax : femaleMax;
    }
    
}