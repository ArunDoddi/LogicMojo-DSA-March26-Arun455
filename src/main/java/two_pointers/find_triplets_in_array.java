package two_pointers;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * find_triplets_in_array
 *
 * @author arund
 * Date: 3/7/26
 * Time: 9:33 PM
 */
public class find_triplets_in_array {
    public static void main(String[] args) {
        int[] arr = {0, -1, 2, -3, 1};
        int sum = 0;

        for(int[] triplets : ArrayOfTriplets(arr, sum)){
            System.out.print(Arrays.toString(triplets) + " ");
        }
    }

    public static List<int[]> ArrayOfTriplets(int[] arr, int sum) {
        List<int[]> list = new ArrayList<>();
        Arrays.sort(arr);
        for (int i = 0; i < arr.length - 1; i++) {
            int left = i + 1;
            int right = arr.length - 1;

            while(left < right){
                int currentSum = arr[i] + arr[left] + arr[right];

                if(currentSum == sum){
                    list.add(new int[]{arr[i], arr[left], arr[right]});
                    left++;
                    right--;
                }else if(currentSum < sum){
                    left++;
                }else {
                    right--;
                }
            }
        }
        return list;
    }
}
