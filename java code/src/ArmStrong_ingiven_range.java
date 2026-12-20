
public class ArmStrong_ingiven_range {
    public static void main(String[] args) {

        boolean found = false;

        for (int num = 1; num <= 999; num++) {
            int n = num;
            int sum = 0;

            while (n > 0) {
                int digit = n % 10;
                sum = sum + digit * digit * digit;
                n = n / 10;
            }

            if (num == sum) {
                found = true;
                break;
            }
        }

        if (found) {
            System.out.println("The number in the given range is Armstrong");
        } else {
            System.out.println("The number in the given range is not Armstrong");
        }
    }
}

