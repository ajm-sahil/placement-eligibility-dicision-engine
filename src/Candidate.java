public class Candidate {
    private String name;
    private Double percentage;
    private int backlogs;
    private int graduationYear;

    public Candidate(String name, Double percentage, int backlogs, int graduationYear) {
        this.name = name;
        this.percentage = percentage;
        this.backlogs = backlogs;
        this.graduationYear = graduationYear;
    }

    public String getName() {
        return name;
    }

    public Double getPercentage() {
        return percentage;
    }

    public int getBacklogs() {
        return backlogs;
    }

    public int getGraduationYear() {
        return graduationYear;
    }
}
