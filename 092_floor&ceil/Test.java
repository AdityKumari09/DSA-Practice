import java.util.Scanner;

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

        System.out.print("Enter the target :- ");
        int target = sc.nextInt();

        int[] result = floorAndCeil(arr, target);

        System.out.print("The floor and ceil values are :- " + result[0] + ", " + result[1]);

        sc.close();
    }

    public static int[] floorAndCeil(int[] nums, int x){
        int low = 0, high = nums.length - 1;
       int floor = -1, ceil = -1;

       while(low <= high){
            int mid = low + (high - low) / 2;

            if(nums[mid] == x){
                return new int[]{x, x};
            }

            else if(nums[mid] < x){
                floor = nums[mid];
                low = mid + 1;
            }

            else {
                ceil = nums[mid];
                high = mid - 1;
            }
       }

       return new int[]{floor, ceil};
    }
}

/*
    Given a sorted array nums and an integer x. Find the floor and ceil of x in 
    nums. The floor of x is the largest element in the array which is smaller 
    than or equal to x. The ceiling of x is the smallest element in the array 
    greater than or equal to x. If no floor or ceil exists, output -1.
*/
