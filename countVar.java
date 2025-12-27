import java.util.Scanner;

public class countVar {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the String : ");
        String n = sc.nextLine();
        sc.close();

        int vowels = 0, consonants = 0, numbers = 0, spaces = 0;

        n = n.toLowerCase();

        for( int i = 1 ; i <= n.length() - 1; i++){
            char ch = n.charAt(i);

            if(ch >= 'a' && ch <= 'z'){
                if(ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u')
                vowels++;
                else
                consonants++;
            }
            else if(ch >= '0' && ch <= '9')
            numbers++;
            else
            spaces++;

        }
        System.out.println("Vowels: " + vowels);
        System.out.println("Consonants: " + consonants);
        System.out.println("Digits: " + numbers);
        System.out.println("Spaces: " + spaces);
    }
    
}
