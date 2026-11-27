import java.util.*

class Minimum_Swaps_to_Group_Elements {
    int minSwap(int[] arr, int k) {
        int leftSwaps = 0;
        int rightSwaps = 0;

        int i=0, j=arr.length-1;

        while(i < j) {
            if(arr[i] <= k) {
                i++;
            } else {
                if(arr[j] <= k && i > 0) {
                    leftSwaps++;
                    i++;
                    j--;
                } else {
                    j--;
                }
            }
        }

        i = 0;
        j = arr.length-1;

        while(i < j) {
            if(arr[j] <= k) {
                j--;
            } else {
                if(arr[i] <= k && j < arr.length-1) {
                    rightSwaps++;
                    i++;
                    j--;
                } else {
                    i++;
                }
            }
        }

        return Math.min(leftSwaps, rightSwaps);
    }
}