package Arrays;
import java.util.HashMap;
import java.util.Scanner;
public class Two_Sum {
    public static int[] twoSum(int[] arr, int target){
        HashMap<Integer, Integer> map = new HashMap<>();

        for(int i = 0; i <arr.length; i++){
            int diff = target - arr[i];

            if(map.containsKey(diff)){
                return new int[]{map.get(diff), i};
            }

            map.put(arr[i], i);

        }

        return new int[]{-1, -1}; //No solution
    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] arr = new int[n]; // Array Size
        int target = sc.nextInt();

        for(int i =0; i<n; i++){ // Array Input
            arr[i] = sc.nextInt();
        }
        int[] result = twoSum(arr, target);

        if(result[0] != -1){
            System.out.println(result[0] + " " + result[1]);

        }else{
            System.out.println("no solution");
        }
        sc.close();

    }
}







// 1_ Brute Force Approch
/* for(int i = 0; i <n ; i++){ // Brute Force approch O(n*2)
            for(int j = i+1; j <n ; j++){
                if(arr[i] + arr[j] == target){
                    System.out.print(arr[i] +" "+ arr[j]);
                }else{
                    System.out.print("No Element addup to Target");

                }
            }
        }


2_ Binery Approch O(n logn):
import java.util.Arrays;
        Arrays.sort(arr);
        int left = 0;
        int right = n-1;
        boolean found = false;

        while(left <= right){
            int sum = arr[left] + arr[right];
            if( sum == target){
                System.out.print("PaAir: " + arr[left] + " " + arr[right]);
                found = true;
                break;
            }else if(sum < target){
                left++;
            }
            else{
                right--;
            }

        }
        if(!found){
            System.out.println("No Element add up to Target");}


 */


