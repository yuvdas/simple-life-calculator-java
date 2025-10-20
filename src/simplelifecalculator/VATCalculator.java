package simplelifecalculator;

import java.util.Scanner;
import java.math.*;

public class VATCalculator {
	private double price, rate;
	public void methodVATCalculator() {
		Scanner input = new Scanner(System.in);
		System.out.println("Price: £");//inputs price
		price = input.nextDouble();//saves to price
		System.out.println("Rate: ");//inputs rate
		rate = input.nextDouble();//saves to rate
		price = price + (price * (rate / 100));//calculates VAT
		price = Math.round(price * 100) / 100;//rounds VAT to 2dp
		System.out.println("£" + price);
	}
}
