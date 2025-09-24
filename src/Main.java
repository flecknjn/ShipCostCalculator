import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);
        double itemPrice = 0;
        double SHIP_COST = 100;
        String trash = "";

        System.out.print("Enter your item's price: ");

        if(in.hasNextDouble()){
            itemPrice = in.nextDouble();
            in.nextLine();

            if(itemPrice >= SHIP_COST){
                System.out.println("\nShipping is free! Your total is " + itemPrice);
            }
            else{
                double itemShip = itemPrice  * 0.02;
                double itemTotal = itemShip + itemPrice;
                System.out.println("\nYour shipping cost is " + itemShip);
                System.out.println("Your total cost is " + itemTotal);
            }
        }
        else{
            trash = in.nextLine();
            System.out.println("\nYou said the item's price was: " + trash);
            System.out.println("Run the program again and enter a valid amount.");
        }
    }
}