import java.util.Scanner;
public class Greatest_of_3numbers {
    public static void main(String[] args){
       Scanner sc = new Scanner(System.in);
       System.out.println("Enter the values");
       int num1 =sc.nextInt();
        int num2 =sc.nextInt();
        int num3 =sc.nextInt();

        if(num1 >= num2 && num1>=num3){
            System.out.println("The number"+ num1 + "is greater");
        }else if(num2>= num1 && num2>= num3){
            System.out.println("The number"+ num2 + "is greater");
        }else{
            System.out.println("The number"+ num3 + "is greater");
        }
    }
}

