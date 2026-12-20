package module4ct;

import java.util.Scanner;

public class GradeStatistics {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		int counter = 10;
		double gradeSum = 0.0;
		double maximum = 0.0;
		double minimum = 00;
		double average = 0.0;
		
		for (int i = 1; i <= counter; i++) {
			System.out.print("Enter grade " + i + ": ");
			double grade = scanner.nextDouble();
			gradeSum = gradeSum + grade;
			
			if (i == 1) {
				maximum = grade;
				minimum = grade;
			}
			else {
				if (grade > maximum) {
					maximum = grade;
				}
				if (grade < minimum) {
					minimum = grade;
				}
			}
		}
		
		average = gradeSum / counter;
		
		System.out.printf("Average: %.2f%n", average);
		System.out.println("Maximum: " + maximum);
		System.out.println("Minimum: " + minimum);

	}

}
