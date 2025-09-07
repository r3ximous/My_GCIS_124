package main.java.unit08;

import java.util.Scanner;
import java.util.ArrayList;

public class Greedy {
    
    public enum Currency
    {
        DOLLAR(1.0,"Dollar"), 
        QUATER(0.25,"Quater"),
        DIME(0.10,"Dime"),
        NICKEL(0.05,"Nickel"), 
        PENNY(0.01,"Penny");

        public double bill;
        public String name;

        Currency(double bill, String name)
        {
            this.bill = bill;
            this.name = name;
        }

        public double getCurrency()
        {
            return this.bill;
        }

        public String toString()
        {
            return this.name;
        }
    }

    public static ArrayList <Currency> makeChange(double payment, double price)
    {
        ArrayList <Currency> change = new ArrayList<Currency>();
        
        while (payment < price )
        {
            System.out.println("Give the money");
            Scanner scanner = new Scanner(System.in);
            payment = scanner.nextDouble();
            scanner.close();
        }
        double change_amount = payment - price;
        System.out.println("Change is: " + change_amount);
        while(change_amount > 0)
        {
            if(change_amount > Currency.DOLLAR.getCurrency())
            {
                change.add(Currency.DOLLAR);
                change_amount --;
            }
            else if(change_amount > Currency.QUATER.getCurrency())
            {
                change.add(Currency.QUATER);
                change_amount -= Currency.QUATER.getCurrency();
            }
            else if(change_amount > Currency.DIME.getCurrency())
            {
                change.add(Currency.DIME);
                change_amount -= Currency.DIME.getCurrency();
            }
            else if(change_amount > Currency.NICKEL.getCurrency())
            {
                change.add(Currency.NICKEL);
                change_amount -= Currency.NICKEL.getCurrency();
            }
            else if(change_amount > Currency.PENNY.getCurrency())
            {
                change.add(Currency.PENNY);
                change_amount -= Currency.PENNY.getCurrency();
            }
            else
            {
                break;
            }
        }

        return change;
    }
}
