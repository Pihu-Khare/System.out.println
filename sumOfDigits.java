import java.util.Scanner;

public class sumOfDigits {
    public static void main(String[] args) 
    {
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter the number : ");
    int a = sc.nextInt();
    sc.close();
    
    int sum = 0;
    while(a!=0){
        int b = a%10;
        sum += b;
        a /= 10;
    }
    System.out.println(sum);
    }

}
