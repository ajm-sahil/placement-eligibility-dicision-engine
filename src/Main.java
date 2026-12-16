import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String name = sc.next();
        Double percentage = sc.nextDouble();
        int backlogs = sc.nextInt();
        int graduationYear = sc.nextInt();

        System.out.println("Candidate : " + name);
        System.out.println("Percenatage : " + percentage);
        System.out.println("Backlogs : " + backlogs);
        System.out.println("Graduation year : " + graduationYear);
        sc.close();
    }
}