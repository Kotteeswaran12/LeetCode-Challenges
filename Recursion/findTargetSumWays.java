
import java.util.HashMap;
import java.util.Map;

/**
 * findTargetSumWays
 */
public class findTargetSumWays {

    public static void main(String[] args) {
        int[] nums = new int[] { 1, 1, 1, 1, 1 };
        int T = 3;
        System.out.println(res(nums, T));
    }

    public static int res(int[] nums, int T) {
        Map<Integer, Integer> map = new HashMap<>();
        map.put(0, 1);
        for (int n : nums) {
            Map<Integer, Integer> temp = new HashMap<>();

            for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
                int keys = entry.getKey();
                int count = entry.getValue();

                temp.put(keys + n, temp.getOrDefault(keys + n, 0) + count);
                temp.put(keys - n, temp.getOrDefault(keys - n, 0) + count);
            }

            map = temp;
        }

        return map.getOrDefault(T, 0);
    }
}