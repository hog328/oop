package models;
import interfaces.ILearning;

public final class Student extends Human implements ILearning { // Финальный (пункт 5)
    private String department;
    private float academicGpa;
    private final String schoolBranch; // Финальное поле (пункт 5)

    public Student(String department, float academicGpa, String identityName, int lifeYears, boolean isInEducation, String schoolBranch) {
        super(identityName, lifeYears, isInEducation);
        this.department = department;
        this.academicGpa = academicGpa;
        this.schoolBranch = schoolBranch;
    }

    @Override
    public String getDailyAction() {
        return "Action: Attending lectures at " + schoolBranch;
    }

    @Override
    public void studyMaterials() {
        System.out.println(identityName + " is reviewing " + department + " materials.");
    }

    @Override
    public void passTest() {
        System.out.println("The student is passing a test with GPA: " + academicGpa);
    }

    public final void showBrief() {
        System.out.println("Student record for: " + identityName);
    }
}