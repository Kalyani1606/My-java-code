public class fibonocci_series {
    public static void main(String[] args){
        int a =0;
        int b=1;
        int c;
        System.out.println( "a=" + a + " b=" + b );

        for(int i =0;i<=10;i++){
            c=a+b;
            System.out.println(c);
            a=b;
            b=c;
        }
    }
}



//public class fibonocci_series {
//    public static void main(String[] args){
//        int a =0;
//        int b=1;
//        int c;
//        System.out.println( "a=" + a + " b=" + b );
//
//        for(int i =0;i<=n;i++){                                // upto nth term
//            c=a+b;
//            System.out.println(c);
//            a=b;
//            b=c;
//        }
//    }
//}