package simplelifecalculator;

import java.util.Scanner;

public class TimesTablesCalculator {
	private double number, multiplier, product;
	public void methodTimesTablesCalculator() {
		Scanner input = new Scanner(System.in);
		System.out.println("Number: ");//inputs number
		number = input.nextDouble();//saves to number
		System.out.println("Multiplier: ");//inputs multiplier
		multiplier = input.nextDouble();//saves to multiplier
		product = number * multiplier;
		System.out.println(product);
	}
}
