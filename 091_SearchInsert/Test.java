import java.util.*;

public class Test {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the size of array :- ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.print("Enter the elements of array in sorted order :- ");

        for(int i = 0; i < n; i++){
            arr[i] = sc.nextInt();
        }

        System.out.print("Enter the desired target :- ");
        int target = sc.nextInt();

        int result = searchInsertBS(arr, target);
        System.out.print("The target is at index :- " + result);

        sc.close();
    }

    public static int searchInsertBS(int[] arr, int target){
        int low = 0, high = arr.length - 1;

        while(low <= high){
            int mid = low + (high - low) / 2;

            if(arr[mid] == target){
                return mid;
            }

            else if(arr[mid] < target){
                low = mid + 1;
            }

            else {
                high = mid - 1;
            }
        }

        return low;
    }
}

/*
    Problem Statement :- Search Insert Position
    Given a sorted array of distinct integers and a target value, return the 
    index if the target is found. If not, return the index where it would be if 
    it were inserted in order.
*/
