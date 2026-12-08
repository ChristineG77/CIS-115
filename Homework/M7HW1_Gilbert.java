import java.util.Scanner;
public class M7HW1_Gilbert {
    public static void main(String[] args) //this was also M4HW1
    {// the sale price and base salary are constants
        final double SALE_PRICE = 4.79, BASE_SALARY = 2000;


        //use the scanner to get the widgets sold and widgets returned
        //declare variables
        Scanner keyboard = new Scanner(System.in);
        int widgets_sold =0,netwidgets_sold=0,widgets_returned=0,netwidgets_returned=0,tot_sold=0;
        double commission_rate = 0,widget_sales=0,commission_amount=0,monthly_salary=0;
        //String name;
        displayInfo();
        netwidgets_sold = getSales(keyboard,widgets_sold);
        
        netwidgets_returned = getReturns(keyboard,widgets_returned);
        tot_sold = calWidSold(netwidgets_sold,netwidgets_returned);
        widget_sales = calWidSalesAmt(netwidgets_sold,SALE_PRICE);
        commission_amount = calComm(commission_rate, widget_sales,tot_sold);
        monthly_salary = calSalary(commission_amount,BASE_SALARY);
        displayValues(netwidgets_sold,netwidgets_returned,tot_sold,widget_sales,commission_amount,monthly_salary);
        keyboard.close();
    }

    public static void displayInfo()
    { 
        System.out.println("Christine Gilbert");
        System.out.println("This program will determine commission and monthly salary based on widgets sold and returned during the week.");
        
    }
    public static int getSales(Scanner keyboard, int widgets_sold)
    {
        int netwidgets_sold=0;
        for (int week = 1;week<5;week++)
            {
                System.out.println("How many widgets did you sell during week "+ week +"? ");
                widgets_sold = keyboard.nextInt();
                netwidgets_sold = widgets_sold + netwidgets_sold;
            }
        return netwidgets_sold;
    }
    public static int getReturns(Scanner keyboard,int widgets_returned)
    {
        int netwidgets_returned=0;
        for (int week = 1;week<5;week++)
            {
                System.out.println("How many widgets were returned during week "+ week +"? ");
                widgets_returned = keyboard.nextInt();
                netwidgets_returned = widgets_returned + netwidgets_returned;
            }
        return netwidgets_returned;
    }
    public static int calWidSold(int netwidgets_sold, int netwidgets_returned)
    {
        
        System.out.println(netwidgets_returned);
        int tot_sold = netwidgets_sold-netwidgets_returned;
        
        return tot_sold;
    }
    public static double calWidSalesAmt(int tot_sold, double SALE_PRICE)
    {
        double widget_sales = tot_sold * SALE_PRICE;
        return widget_sales;
    }
    public static double calComm(double commission_rate, double widget_sales,int tot_sold)
    {if (tot_sold <= 100)
            
                commission_rate = .1;
            
            else if (tot_sold <= 199)
                commission_rate = .15;

            else if (tot_sold <= 299)
                commission_rate = .2;
            
            else if (tot_sold >= 300)
                commission_rate = .25;
            else;
        double commission_amount = commission_rate * widget_sales;
        return commission_amount;
    }
    public static double calSalary(double commission_amount, double BASE_SALARY)
    {
        double monthly_salary = commission_amount + BASE_SALARY;
        return monthly_salary;
    }
    public static void displayValues(int netwidgets_sold, int netwidgets_returned, int tot_sold, double widget_sales, double commission_amount, double monthly_salary)
    {
        System.out.println("Employee Name: Christine Gilbert");
        System.out.println("Widgets Sold:"+netwidgets_sold);
        System.out.println("Widgets Returned:"+netwidgets_returned);
        System.out.println("Net Widgets Sold:"+tot_sold);
        System.out.println("Widget Sales Amount: $"+widget_sales);
        System.out.println("Commission Amount: $"+commission_amount);
        System.out.println("Monthly Salary: $"+monthly_salary);
    }
}
