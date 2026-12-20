public class perfect_square {
    public static void main(String[] args) {

        int num = 25;
        int flag = 0;

        for (int i = 1; i <= num; i++) {
            if (i * i == num) {
                flag = 1;
                break;
            }
        }

        if (flag == 1) {
            System.out.println("Perfect Square Found");
        } else {
            System.out.println("Perfect Square Not Found");
        }



    }
}

//what is flag doing here
//flag will remind us where the match was found or no
