package LeetCode_150;

import java.util.*;

class Solution{
    public void merge(int[] nums1, int m, int[] nums2, int n){
        int i = m -1;
        int j = n - 1;
        int k = m + n - 1;

        while(i>=0 && j >=0){
            if(nums1[i] > nums2[j]){
                nums1[k] = nums1[i];
                i -= 1;
            }else{
                nums1[k] = nums2[j];
                j -= 1;
            }
            k -= 1;
        }

        while(j >=0){
            nums1[k] = nums2[j];
            j -= 1;
            k -= 1;
        }

    }
}
public class Merge_2_arrays {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        // input of nums1
        System.out.println("Enter the size of the Array: ");
        int size1 = sc.nextInt();
        int [] nums1 = new int[size1];

        System.out.println("Enter the elements of nums1: ");
        for(int i = 0; i<size1;i++){
            nums1[i] = sc.nextInt();
        }


        System.out.print("Enter the Valid Elements (m) in nums1: ");
        int m = sc.nextInt();

        // input of nums2
        System.out.println("Enter the Size of nums2: ");
        int n = sc.nextInt();
        int [] nums2 = new int[n];

        System.out.println("Enter nums2 Array Elements: ");
        for(int j = 0; j < n; j++){
            nums2[j] = sc.nextInt();
        }

        //Call Merge

        Solution sol = new Solution();
        sol.merge(nums1, m, nums2, n);

        System.out.println("Merged Array: ");
        for(int num: nums1){
            System.out.print(num + " ");
        }
        sc.close();
    }

}
