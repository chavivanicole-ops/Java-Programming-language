import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("How many students? ");
        int count = input.nextInt();
        input.nextLine();

        double total = 0;

        for (int i = 1; i <= count; i++) {
            System.out.print("Name of student " + i + ": ");
            String name = input.nextLine();

            System.out.print("Mark for " + name + " (0-100): ");
            double mark = input.nextDouble();
            input.nextLine();

            String grade;
            if (mark >= 70) {
                grade = "A";
            } else if (mark >= 50) {
                grade = "B";
            } else if (mark >= 40) {
                grade = "C";
            } else {
                grade = "F";
            }

            System.out.println(name + " got " + mark + " -> Grade " + grade);
            total = total + mark;
        }

        System.out.println("Class average: " + total / count);
    }
}
