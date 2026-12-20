public class power_of_number {
    public static void main(String[] args){
        int base=2;
        int power=6;
        int result=1;

                for(int i=1;i<=power;i++){
                    result=result*base;
                }
                System.out.println("The power of the number is " + result);
    }
}
