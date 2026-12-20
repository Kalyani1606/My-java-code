public class primenumornot {
    public static void main(String[] args){
        int num =2;
        int count =0;
        for(int i=1; i<=9;i++){
            if(num % i  ==0){
                count++;
            }
        }
        if (count == 2) {
            System.out.println("it is a prime number");
        }
        else{
            System.out.println("it is a  not prime number");
        }
    }


}
