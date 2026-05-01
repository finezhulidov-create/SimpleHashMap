import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

public class Test {
    public static void main(String[] args) {
        Random random = new Random();
        int[] arr = new int[1000000];
        int targ = 10;
        for (int i = 0; i < arr.length; i++) {
            arr[i] = random.nextInt(90);
        }
        System.out.println(Arrays.toString(arr));
        double start = System.currentTimeMillis();
       int[] result =  twoSum(arr, targ);
       double end = System.currentTimeMillis() - start;
        System.out.println(Arrays.toString(result) + " " + end);

        double start2 = System.currentTimeMillis();
        int[] result2 =  twoSums(arr, targ);
        double end2 = System.currentTimeMillis() - start2;
        System.out.println(Arrays.toString(result2) + " " + end2);
    }
    private static int[] twoSum(int[] arr, int target){
        SimpleHashMap<Integer, Integer> map = new SimpleHashMap<>();
        for (int i = 0; i < arr.length; i++) {
            int c = target - arr[i];
            if (map.containsKey(c)){
                return new int[]{map.get(c), i};
            }
            map.put(arr[i], i);
        }
        return new int[]{};
    }

    private static int[] twoSums(int[] nums, int target){
        Map<Integer,Integer> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            int c = target - nums[i];
            if (map.containsKey(c)){
                return new int[]{map.get(c), i};
            }
            map.put(nums[i], i);
        }
        return new int[]{};
    }
}
