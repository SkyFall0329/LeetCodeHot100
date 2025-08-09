import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Vector;

public class LongestConsecutive_128 {
    public int longestConsecutive(int[] nums) {
        HashSet<Integer> set = new HashSet<>();
        for (int num : nums) {
            set.add(num);
        }
        System.out.println(set);
        int cnt = 0, maxCnt = 0;
        for (int num : set) {
            cnt = 1;
            if (!set.contains(num - 1)) {
                while (set.contains(num + 1)) {
                    ++cnt;
                    ++num;
                }
                maxCnt = Math.max(maxCnt, cnt);
            }
        }
        return maxCnt;
    }

    public static void main(String[] args) {
        LongestConsecutive_128 obj = new LongestConsecutive_128();
        System.out.println(obj.longestConsecutive(new int[]{100, 4, 200, 1, 3, 2,0,0,0}));
    }
}
