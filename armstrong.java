import java.util.Scanner;

public class armstrong 
{
    public static void main(String[] args) 
    {
     Scanner sc = new Scanner(System.in);
     System.out.println("Enter the number : ");
     int a = sc.nextInt();
     sc.close();

     int original = a;
     int sum = 0;
     
     int digits = 0;
     int t = a;
     while(t != 0)
     {
        digits++;
        t /= 10;
     }

     t = a;
     while (t != 0) 
     {
        int digit = t%10;
        sum += Math.pow(digit, digits);
        t /= 10;
     }
     if(original==sum)
     System.out.println(original + " is an ARMSTRONG number");
     else
     System.out.println(original + " is NOT an armstrong number");
    }
    
}
