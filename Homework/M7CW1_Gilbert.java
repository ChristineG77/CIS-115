import java.util.Scanner;

public class M7CW1_Gilbert
{
    public static void main(String[] args)
    {
        Scanner input = new Scanner(System.in);
        int choice;
        do
        {
            System.out.println("\n=== Java Function Practice Menu ===");
            System.out.println("1. Add two integers");
            System.out.println("2. Greet user");
            System.out.println("3. Area of a circle");
            System.out.println("4. Larger of two numbers");
            System.out.println("5. Farenheit to Celsius");
            System.out.println("6. Show student info");
            System.out.println("7. Discounted price");
            System.out.println("8. Check even or odd");
            System.out.println("9. String length");
            System.out.println("10. Average of three numbers");
            System.out.println("0. Exit");
            System.out.println("Enter your choice: ");
            choice = input.nextInt();
            input.nextLine();

            switch (choice)
            {
                case 1:
                {
                    System.out.print("Enter two integers: ");
                    int a = input.nextInt(), b = input.nextInt();
                    System.out.println("Sum = " + add(a,b));//create the add method
                }
                case 2:
                {
                    System.out.print("Enter your name: ");
                    String name = input.nextLine();
                    greet(name); //create greet method
                }
                case 3:
                {
                    System.out.print("Enter radius: ");
                    double r = input.nextDouble();
                    System.out.println("Area = " + circleArea(r));//create the circleArea method
                }
                case 4:
                {
                    System.out.print("Enter two numbers: ");
                    int x = input.nextInt(), y = input.nextInt();
                    larger(x,y);//make larger method
                }
                case 5:
                {
                    System.out.print("Enter Farenheit temperature: ");
                    double f = input.nextDouble();
                    System.out.println("Clesius = " + toCelsius(f));//create toCelsius method
                }
                case 6:
                {
                    System.out.print("Enter student name: ");
                    String sname = input.nextLine();
                    System.out.println("Enter grade: ");
                    int grade = input.nextInt();
                    showStudent(sname,grade);//make this method
                }
                case 7:
                {
                    System.out.print("Enter price and discount (%): ");
                    double price = input.nextDouble(), percent = input.nextDouble();
                    System.out.println("Discounted price = " + discountedPrice(price,percent));//make this method
                }
                case 8:
                {
                    System.out.print("Enter a number: ");
                    int n = input.nextInt();
                    System.out.println("This number is " + isEvenOdd(n));
                    //create this method use modulus
                }
                case 9:
                {
                    System.out.print("Enter a string: ");
                    String str = input.nextLine();
                    System.out.println("Length = " + strLength(str));//create this method
                }
                case 10:
                {
                    System.out.print("Enter three integers: ");
                    int n1 = input.nextInt(), n2 = input.nextInt(), n3 = input.nextInt();
                    System.out.println("Average = " + average(n1,n2,n3));//create this method
                }
                case 0:
                {
                    System.out.print("Exiting Program. Goodbye!");
                }
                default:
                {
                    System.out.println("Invalid choice. Try again.");
                }
            }
            
        }
        while (choice != 0);
            input.close();
    }
    //create methods here
    public static int add(int a, int b)
    {
        return a+b;
    }

    public static String greet(String name)
    {
        return "Hello, "+name;
    }

    public static double circleArea(double r)
    {
        double area;
        area = (3.14 * (r*r));
        return area;
    }
    public static String larger(int x, int y)
    {
        String answer;
        if (x<y);
            answer = (y + "is larger than " + x);
        if (y<x);
            answer = (x + "is larger than " + y);
        return answer;
    }
    public static double toCelsius(double f)
    {
        double C;
        C = ((f-31)*.55);
        return C;
    }
    public static void showStudent(String sname,int grade)
    {
        System.out.println("Name: "+sname + " Grade: "+grade);
    }
    public static double discountedPrice(double price,double percent)
    {
        double dprice,fprice;
        dprice = (price * percent);
        fprice = price - dprice;
        return fprice;
    }
    public static String isEvenOdd(int n)
    {
        int EvenOdd;
        EvenOdd = n%2;
        if (EvenOdd != 0)
        {
            return "Odd";
        }
        else
        {
            return "Even";
        }
    }
    public static int strLength(String str)
    {
        int lettercount = str.length();
        return lettercount;
    }
    public static double average(int n1,int n2,int n3)
    {
        double aver = (n1+n2+n3)/3;
        return aver;
    }
}