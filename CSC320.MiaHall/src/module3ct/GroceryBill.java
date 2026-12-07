package module3ct;

import java.util.Scanner;

public class GroceryBill {

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		  		
		System.out.println("Welcome to the grocery bill calculator.");
		System.out.println("Enter the coupon amount as a decimal. (ex/ .10):");
		  		
		double couponAmount = input.nextDouble();
		  		
		if ((couponAmount > 1.0) || (couponAmount <= 0)) {
		  			couponAmount = 0.10;
		}
		  		
		System.out.println("Enter grocery bills for the past four weeks.");
		  		
		double week1 = input.nextDouble();
		double week2 = input.nextDouble();
		double week3 = input.nextDouble();
		double week4 = input.nextDouble();
		
		double total = week1 + week2 + week3 + week4;
		double average = total / 4;
		
		double discountedTotal = (week1 + week2 + week3 + week4) * ( 1 - couponAmount);
		double discountedAverage = (total / 4) * (1 - couponAmount);
		
		System.out.printf("The total of the grocery bills for the past four weeks is: $%.2f.%n", total);
		System.out.printf("The average of the past four weeks of grocery bills is: $%.2f.%n", average);
		System.out.printf("With the coupon, the total of the past four weeks of grocery bills is: $%.2f.%n", discountedTotal);
		System.out.printf("With the coupon, the average grocery costs for the past four weeks is: $%.2f.%n%n", discountedAverage);
		
		System.out.println("Thanks for using the Grocery Bill Calculator.");
		
		  		
		  		
	}

}
