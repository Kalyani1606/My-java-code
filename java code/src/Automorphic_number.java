public class Automorphic_number {
    public static void main(String[] args){
        int num=25;
        int square=num*num;
        int n=num;

        while(n!=0){
            if(n%10 !=square % 10) {
                break;
            }
                n=n/10;
                square=square/10;

        }
        if(n==0) {
            System.out.println("The number is automorphic");
        }
        else{
            System.out.println("The number is automorphic");
        }

    }
}
