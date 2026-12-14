package src;

public class map {

    public BpCategory classify(int systolic, int diastolic) {
        validate(systolic, diastolic);

        if (systolic >= 140 || diastolic >= 90) {
            return BpCategory.HIGH;
        }
        if (systolic < 90 || diastolic < 60) {
            return BpCategory.LOW;
        }
        if (systolic >= 120 || diastolic >= 80) {
            return BpCategory.AT_RISK;
        }
        return BpCategory.NORMAL;
    }

    public double calculateMap(int systolic, int diastolic) {
        validate(systolic, diastolic);
        double meanArterialPressure = (systolic + 2.0 * diastolic) / 3.0;
        return Math.round(meanArterialPressure * 10.0) / 10.0;
    }

    private void validate(int systolic, int diastolic) {
        if (systolic < 70 || systolic > 250) {
            throw new IllegalArgumentException("Systolic pressure must be between 70 and 250.");
        }
        if (diastolic < 40 || diastolic > 150) {
            throw new IllegalArgumentException("Diastolic pressure must be between 40 and 150.");
        }
        if (systolic <= diastolic) {
            throw new IllegalArgumentException("Systolic pressure must be greater than diastolic pressure.");
        }
    }
}
