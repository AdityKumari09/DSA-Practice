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

        int result = lowerBoundSearch(arr, target);
        System.out.print("Lower bound found at :- " + result);

        sc.close();

    }

    public static int lowerBoundSearch(int[] arr, int target){
        int low = 0, high = arr.length - 1;
        int ans = arr.length;

        while(low <= high){
            int mid = low + (high - low) / 2;

            if(arr[mid] >= target){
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
    problem statement :- Lower Bound
    Given a sorted array of nums and an integer x, write a program to find the 
    lower bound of x.
    The lower bound algorithm finds the first and smallest index in a sorted 
    array where the value at that index is greater than or equal to a given key 
    i.e. x.
    If no such index is found, return the size of the array.

    Example :- 
    Input : nums = [3,5,8,15,19], x = 9
    Output: 3
    Explanation:
    Index 3 is the smallest index such that arr[3] >= x.
*/
