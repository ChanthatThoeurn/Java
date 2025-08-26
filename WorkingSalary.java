package Method;

import java.util.Scanner;

public class WorkingSalary {
    static Scanner input = new Scanner(System.in);



    static void calculateSalary(int hours) {
        int ratePerHour = 8;
        double salary = hours * ratePerHour;
        double result = salary * 25;

        double Bunos = 0;
        if (hours >= 40) {
            Bunos = result *= 1.5;
        }

        System.out.println("Hours Worked: " + hours);
        System.out.println("Salary: " + salary);
        System.out.println("last Salary: " + result);
        System.out.println("hours > 40 " + Bunos);
    }

    public static void main(String[] args) {

        calculateSalary(10);
    }
}
