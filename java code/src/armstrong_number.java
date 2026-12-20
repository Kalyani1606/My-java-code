public class armstrong_number {
    public static void main(String[] args){
        int n =5654;
        int original=n;
        int sum=0;

        while(n >0){
           int digit = n % 10;
           sum=sum+digit*digit*digit;
           n=n/10;
        }
        if(original== sum){
            System.out.println("The number is a armstrong");
        }
        else{
            System.out.println("The number is a not armstrong");
        }
    }
}
