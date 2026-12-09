import java.util.Scanner;
public class GilbertFinal {
    


    //subtotal,tax,total
    //make sure to have a check for negative numbers that then re-prompts the user to re-enter the variable
    public static void main(String[] args)
{
    final double TAX = .07;
    Scanner keyboard = new Scanner(System.in);
    displayInfo();
    int itemcount = getItemCount(keyboard);
    double total = getItemPrice(keyboard, itemcount);
    double sales_tax = getSalesTax(total,TAX);
    double final_total = getTotalOwed(total,sales_tax);
    displayValues(itemcount, total, sales_tax, final_total);
}

public static void displayInfo()
{
System.out.println("Christine Gilbert");
System.out.println("2026 Fall CIS 115 Final Exam");
System.out.println("I did not use AI to help me with this final.");
System.out.println("I used ony concepts covered in class.");
}

public static int getItemCount(Scanner keyboard)
{
    System.out.println("How many items do you plan to purchase today?: ");
    int itemcount = keyboard.nextInt();
    return itemcount;
}

public static double getItemPrice (Scanner keyboard, int itemcount)
{
    double itemprice = 0,total = 0;
    
    for (int i = 1; i <= itemcount;i++)
    {
        
        System.out.println("Enter item #"+i+":");
        itemprice = keyboard.nextDouble();
        while (itemprice < 0)
        {
            System.out.println("Item price cannot be less than 0! Please try again!");
            System.out.println("Enter item #"+i+":");
            itemprice = keyboard.nextDouble();
        }
        
        total += itemprice;
    }
    return total;
}

public static double getSalesTax(double total, double TAX)
{
    double sales_tax = total * TAX;
    return sales_tax;
}

public static double getTotalOwed(double total,double sales_tax)
{
    double final_total = total + sales_tax;
    return final_total;
}

public static void displayValues(int itemcount,double total,double sales_tax,double final_total)
{
    System.out.println("Number of items:"+itemcount);
    System.out.println("Subtotal: "+total);
    System.out.println("Tax Due: "+sales_tax);
    System.out.println("Total Owed: "+final_total);

}

}
