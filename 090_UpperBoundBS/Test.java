
import java.util.*;

public class Test {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the size of array :- ");
        int n = sc.nextInt();

        System.out.print("Enter the element of array in sorted order:- ");
        int[] arr = new int[n];

        for(int i = 0; i < n; i++){
            arr[i] = sc.nextInt();
        }

        System.out.print("Enter the target :- ");
        int target = sc.nextInt();

        int result = upperBoundSearch(arr, target);
        System.out.print("Upper bound found at :- " + result);

        sc.close();

    }

    public static int upperBoundSearch(int[] arr, int target){
        int low = 0, high = arr.length - 1;
        int ans = arr.length;

        while(low <= high){
            int mid = low + (high - low) / 2;

            if(arr[mid] > target){
                ans = mid;
                high = mid - 1;
            }

            else {
                low = mid + 1;
            }
        }

        return ans;
    }
}

/*
    Problem Statement :- 
    Given a sorted array of nums and an integer x, write a program to find the 
    upper bound of x.
    The upper bound of x is defined as the smallest index i such that nums[i] > x.
    If no such index is found, return the size of the array.
*/
