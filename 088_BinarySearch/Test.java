import java.util.Scanner;

public class Test {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the size of array :- ");
        int n = sc.nextInt();

        System.out.print("Enter the elements of array in sorted order :- ");
        int[] arr = new int[n];

        for(int i = 0; i < n; i++){
            arr[i] = sc.nextInt();
        }

        System.out.print("Enter the desired target :- ");
        int target = sc.nextInt();
        
        int resultantIndex = binarySearch(arr, target);

        System.out.print("Target found at :- " + resultantIndex);

        sc.close();
        
    }

    public static int binarySearch(int[] arr, int target){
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

        return -1;
    }
}
