package two_pointers;

/**
 * remove_duplicates using duplicates
 *
 * @author arund
 * Date: 3/7/26
 * Time: 10:04 PM
 */
public class remove_duplicates {
    public static void main(String[] args) {
        int[] arr = {1, 1, 2, 2, 2, 3, 4, 4};
        System.out.println(length_of_arr(arr));
    }

    public static int length_of_arr(int[] arr){
        if(arr.length == 0) return 0;

        int uniqueCount = 1;

        for(int i = 1; i < arr.length; i++){
            if(arr[i] == arr[i-1]) continue;
            uniqueCount++;
        }
        return uniqueCount;
    }
}
