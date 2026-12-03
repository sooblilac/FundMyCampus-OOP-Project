import java.util.List;

public class SocioeconomicScholarship extends Scholarship {

    private double requiredGWA;
    private int minYearLevel;
    private int maxYearLevel;
    private double maxIncome;

    public SocioeconomicScholarship(
            String scholarshipName,
            double requiredGWA,
            int minYearLevel,
            int maxYearLevel,
            double maxIncome,
            List<String> requirements) {

        super(scholarshipName, requirements);
        this.requiredGWA = requiredGWA;
        this.minYearLevel = minYearLevel;
        this.maxYearLevel = maxYearLevel;
        this.maxIncome = maxIncome;
    }

    @Override
    public boolean evaluateEligibility(Student s) {
        return s.getAnnualFamilyIncome() <= maxIncome
            && s.getStudentGWA() <= requiredGWA
            && s.getYearLevel() >= minYearLevel
            && s.getYearLevel() <= maxYearLevel;
    }
}