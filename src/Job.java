public class Job {
    private String company;
    private String role;
    private Double minimumPercentage;
    private int maximumBacklogs;
    private int requiredGraduationYear;

    public Job(String company, String role, Double minimumPercentage, int maximumBacklogs, int requiredGraduationYear) {
        this.company = company;
        this.role = role;
        this.minimumPercentage = minimumPercentage;
        this.maximumBacklogs = maximumBacklogs;
        this.requiredGraduationYear = requiredGraduationYear;
    }

    public String getCompany() {
        return company;
    }

    public String getRole() {
        return role;
    }

    public Double getMinimumPercentage() {
        return minimumPercentage;
    }

    public int getMaximumBacklogs() {
        return maximumBacklogs;
    }

    public int getRequiredGraduationYear() {
        return requiredGraduationYear;
    }
}
