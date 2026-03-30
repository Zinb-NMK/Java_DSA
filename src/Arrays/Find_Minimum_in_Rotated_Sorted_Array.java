package Arrays;
import java.util.*;

public class Find_Minimum_in_Rotated_Sorted_Array {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter number of elements: ");
        int n = sc.nextInt();

        int[] nums = new int[n];
        System.out.println("Enter elements: ");

        for(int i = 0; i< n;i++){
            nums[i] = sc.nextInt();
        }

        // Call Function
        Solution sol = new Solution();
        int result = sol.findMin(nums);

        // Output
        System.out.println("minium element: " + result);

        sc.close();

    }
}
class Solution{
    public int findMin(int[] nums){
        int left = 0;
        int right = nums.length - 1;

        while(left < right){
            int mid = (left + right) / 2;

            if(nums[mid] > nums[right]){
                left = mid + 1;

            }else{
                right = mid;
            }
        }
        return nums[left];

    }

}