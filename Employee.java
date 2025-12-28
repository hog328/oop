package models;
import interfaces.ILearning;
import interfaces.IProfessional;

public class Employee extends Human implements ILearning, IProfessional {
    private String jobRole;
    private double monthlyPay;

    public Employee(String jobRole, double monthlyPay, String identityName, int lifeYears, boolean isInEducation) {
        super(identityName, lifeYears, isInEducation);
        this.jobRole = jobRole;
        this.monthlyPay = monthlyPay;
    }

    @Override
    public String getDailyAction() {
        return "Action: Fulfilling duties as " + jobRole;
    }

    @Override
    public void completeProject() {
        System.out.println(identityName + " finished the work project.");
    }

    @Override
    public void attendMeeting() {
        System.out.println("Employee is in a meeting. Salary: " + monthlyPay);
    }

    @Override
    public void studyMaterials() {
        System.out.println("Employee is learning new corporate skills.");
    }

    @Override
    public void passTest() {
        System.out.println("Employee is passing a qualification exam.");
    }
}
