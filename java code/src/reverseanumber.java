import java.util.Scanner;
public class reverseanumber {
    public static void main (String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number");
        int num =sc.nextInt();

        int rev=0;
        while(num!=0){
            int digit = num %10;
            rev =rev*10 + digit;
            num = num/10;
        }
        System.out.println("The sum of digits are" + rev);
    }
}
