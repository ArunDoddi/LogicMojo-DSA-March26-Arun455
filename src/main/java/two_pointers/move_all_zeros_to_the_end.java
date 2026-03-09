package two_pointers;

import java.util.Arrays;

/**
 * move_all_zeros_to_the_end using index manipulation
 *
 * @author arund
 * Date: 3/7/26
 * Time: 10:18 PM
 */
public class move_all_zeros_to_the_end {
    public static void main(String[] args) {
        int[] arr = {10,23,0,53,0,2,1,0};

        System.out.println(Arrays.toString(zeros_at_the_end(arr)));
    }

    private static int[] zeros_at_the_end(int[] arr){
        if(arr == null || arr.length == 0) return arr;

        int k = 0;

        for(int num : arr){
            if(num != 0){
                arr[k++] = num;
            }
        }

        while(k < arr.length){
            arr[k++] = 0;
        }
        return arr;
    }
}
