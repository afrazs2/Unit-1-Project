

import java.util.Scanner;


public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        // get user input
        System.out.println("Hello, how many people will be dining today?");

        int totalppl = scan.nextInt(); // This pretty much just takes an input of how many people are dining
        System.out.println("What is your total bill?");
        double totalbill = scan.nextDouble(); // takes the input of the total bill. Note that we dont need to round this one due to the fact that the input should already be rounded to the nearest hundredth
        System.out.println("And by what percentage would you like to tip today? Please enter as a whole number and not by a percentage");
        double tippercentage = scan.nextDouble(); // takes the input of the tip percentage. This along with the other 3 are essential in order to get the total amt per person, total amt including tip, total amount per person including tip and the amount of tip by each person.


      // calculating tip
        double totalprice = Math.round(((totalbill / 100.0) * (100 + tippercentage)) * 100.0) / 100.0; // Calculates the total price by dividing the total bill by 100 to get 1%, and then multiplying it by 100+whatever the tip percentage amount is to get the total amount + tip, and then we multiply it by 100 and use the mathround function to make sure it closes off at the nearest hundredth like money does, and then divide by 100 to get the actual total
        double tip = Math.round((totalprice - totalbill) * 100.0) / 100.0; // we use the new total price variable and subtract the original totalbill from it to get the tip amount. Then we use the same feature as we did previously in totalprice to round it off to nearest hundredth.
        double pricepp = Math.round((totalprice / totalppl) * 100.0) / 100.0; // price per person is just total price divided by amount of people, then the same feature of mathround to round it
        double tpp = Math.round((tip / totalppl) * 100.0) / 100.0; // we find the total tip per each person by doing the same as pricepp but with tip amt instead of totalprice


        System.out.println("-----------------------------------------------------------------");
        System.out.println("|Please do not add any symbols, just the numerical values please!|");
        System.out.println("___________________________________________________________________");
        System.out.println();
        System.out.println("Your total bill is:$ " + totalbill);
        System.out.println("Your tip percentage of choice is:% " + tippercentage);
        System.out.println("The total amount of people at the table are: " + totalppl);
        System.out.println();
        System.out.println("---------------");
        System.out.println("| Total tip amount:$ " + tip + " |");
        System.out.println("----------------");
        System.out.println("| Total bill cost:$ " + totalprice + " |");
        System.out.println("------------------");
        System.out.println("| Tip per person:$ " + tpp + " |");
        System.out.println("---------------");
        System.out.println("| Total bill per person: $ " + pricepp + " |");
        System.out.println(" -------------------- ");
    }
}


