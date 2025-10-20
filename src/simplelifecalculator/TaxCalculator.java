package simplelifecalculator;

import java.util.Scanner;
import java.math.*;

public class TaxCalculator {
	private double income, totalTax, band1Tax, band2Tax, band3Tax, band4Tax;
	public void methodTaxCalculator() {
		Scanner input = new Scanner(System.in);
		System.out.println("Annual income: £");//inputs income
		income = input.nextDouble();//saves to income
		if (income > 12570 & income <= 50270) { //if £12570 < income < £50270
			band2Tax = (income - 12570) * 0.2;//20% of income - personal allowance
            totalTax = band1Tax + band2Tax;//adds all tax bands together
		}
        else if (income > 50270 & income <= 125140){ //if £50270 < income < £125140
            band2Tax = 37700 * 0.2;//37700 = amount between basic rate and higher rate
            band3Tax = (income - 37700 - 12570) * 0.4;//40% of income - basic rate - personal allowance
            totalTax = band1Tax + band2Tax + band3Tax;//adds all tax bands together
        }
        else if (income > 125140){ //if income > £125140
            band2Tax = 37700 * 0.2;//37700 = amount between basic rate and higher rate
            band3Tax = 74869 * 0.4;//74869 = amount between higher rate and additional rate
            band4Tax = (income - 74869 - 37700) * 0.45;//45% of income - basic rate - personal allowance
            totalTax = band1Tax + band2Tax + band3Tax + band4Tax;//adds all tax bands together
        }
		System.out.println("£" + totalTax);
	}
}
