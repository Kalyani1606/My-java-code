public class palidromofword {
    public static void main(String[] args){
        String word = "madam";
        String rev="";
        for(int i=word.length()-1; i>=0;i--){
            rev=rev+ word.charAt(i);
        }
        if(rev.equals(word)){
            System.out.println("It is a plaidrom");
        }else {
            System.out.println("It is not a plaidrom");
        }

    }
}
