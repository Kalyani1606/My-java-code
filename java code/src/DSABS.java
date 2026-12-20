public class DSABS {
    public static void main(String[] args) {
        int[] arr = {10, 20, 30, 40, 50, 60};
        int left = 0;
        int higher = arr.length - 1;
        int mid = 0;
        int target = 10;
        Boolean found = false;

        while (left <= higher) {
            mid = left + (higher - left) / 2;

            if (target == arr[mid]) {
                System.out.println("Element is found at mis " + mid);
                found = true;
                break;
            }
            if (target > arr[mid]) {
                left = mid + 1;
            } else {
                higher = mid - 1;
            }

        }
            if (found == false) {
                System.out.println("Element was not found ");
            }
        }
    }





