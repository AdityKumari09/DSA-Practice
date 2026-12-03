import java.util.*;

public class Test2 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the size of array :- ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.print("Enter the elements of array :- ");
        for (int i = 0; i < n; i++){
            arr[i] = sc.nextInt();
        }

        List<List<Integer>> result = threeSum(arr);
        System.out.print("Triplet with sum 0 :- ");
        for(List<Integer> triplet : result){
            System.out.println(triplet);
        }

        sc.close();

    }

    public static List<List<Integer>> threeSum(int[] arr){
        HashSet<List<Integer>> uniqueTriplet = new HashSet<>();

        for(int i = 0; i < arr.length; i++){
            HashSet<Integer> set = new HashSet<>();

            for(int j = i + 1; j < arr.length; j++){
                int third = -(arr[i] + arr[j]);

                if(set.contains(third)){
                    ArrayList<Integer> list = new ArrayList<>();
                    list.add(arr[i]); list.add(arr[j]); list.add(third);
                    Collections.sort(list);
                    uniqueTriplet.add(list);
                }

                set.add(arr[j]);
            }
        }

        return new ArrayList<>(uniqueTriplet);
    }
}
