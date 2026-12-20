package module3ct;

import java.util.Scanner;

public class GroceryBill {
	// Program will collect information on cost of groceries for the past four weeks and a coupon value.
	// Program will calculate total and average of groceries with and without coupon.

	public static void main(String[] args) {
		//ignore resource leak
		@SuppressWarnings("resource")
		Scanner input = new Scanner(System.in);
		  		
		System.out.println("Welcome to the grocery bill calculator.");
		//Coupon value
		System.out.println("Enter the coupon amount as a decimal. (ex/ .10):");
		  		
		double couponAmount = input.nextDouble();
		  		
		if ((couponAmount > 1.0) || (couponAmount <= 0)) {
		  			couponAmount = 0.10;
		}
		  		
		System.out.println("Enter grocery bills for the past four weeks.");
		
		//Collect all four weeks of groceries  		
		double week1 = input.nextDouble();
		double week2 = input.nextDouble();
		double week3 = input.nextDouble();
		double week4 = input.nextDouble();
		
		//Calculate total and average
		double total = week1 + week2 + week3 + week4;
		double average = total / 4;
		
		//Calculate the total and average with the coupon
		double discountedTotal = (total) * ( 1 - couponAmount);
		double discountedAverage = (total / 4) * (1 - couponAmount);
		
		//Output calculated totals
		System.out.printf("The total of the grocery bills for the past four weeks is: $%.2f.%n", total);
		System.out.printf("The average of the past four weeks of grocery bills is: $%.2f.%n", average);
		System.out.printf("With the coupon, the total of the past four weeks of grocery bills is: $%.2f.%n", discountedTotal);
		System.out.printf("With the coupon, the average grocery costs for the past four weeks is: $%.2f.%n%n", discountedAverage);
		
		System.out.println("Thanks for using the Grocery Bill Calculator.");
		
		  		
		  		
	}

}
