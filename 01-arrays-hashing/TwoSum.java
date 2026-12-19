// Problem: LeetCode #1 - Two Sum
// Time: O(n), Space: O(n)

import java.util.*;

public class TwoSum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the size of array");
        int n = sc.nextInt();
        int[] nums = new int[n];
        for (int i = 0; i < n; i++) {
            nums[i] = sc.nextInt();
        }

        System.out.println("Enter the target");
        int target = sc.nextInt();

        Map<Integer, Integer> map = new HashMap<>(); // value -> index
        for (int i = 0; i < n; i++) {
            int needed = target - nums[i];
            if (map.containsKey(needed)) {
                System.out.println(map.get(needed) + " " + i);
                break;
            }
            map.put(nums[i], i);
        }

        sc.close();
    }
}
