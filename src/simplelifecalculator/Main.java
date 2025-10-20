package simplelifecalculator;

import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
		int choice; //input for converter
		boolean on = true; //enables loop
		Scanner input = new Scanner(System.in);
		VATCalculator callVATCalculator = new VATCalculator();//imports VATCalculator
		TaxCalculator callTaxCalculator = new TaxCalculator();//imports TAXCalculator
		TimesTablesCalculator callTimesTablesCalculator = new TimesTablesCalculator();//imports TimesTableCalculator
		while (on == true) {
			System.out.println("Simple Life Calculator\n(1)VAT Calculator\n(2)Tax Calculator\n(3)Times Table Calculator\n");
			choice = input.nextInt();//saves to unitEntered
			if (choice == 1) {
				callVATCalculator.methodVATCalculator();
			}
			if (choice == 2) {
				callTaxCalculator.methodTaxCalculator();
			}
			if (choice == 3) {
				callTimesTablesCalculator.methodTimesTablesCalculator();
			}
		}
	}
}
