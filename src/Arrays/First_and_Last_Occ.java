package Arrays;
import java.util.*;
public class First_and_Last_Occ {
    public static void main (String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int [] arr = new int[n];
        int target = sc.nextInt();

        for(int i = 0; i <n; i++){
            arr[i] = sc.nextInt();
        }



    }
}



/*
1__ Brut Force Approch:-------- O(n)
        int first = -1;
        int last = -1;

        for(int i = 0; i <n ; i++){
            if(arr[i] == target){
                if(first == -1){
                    first = i;
                }
                last = i;
            }

        }
        System.out.println(first + " " + last);


 */