import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Merge_56 {
    public int[][] merge(int[][] intervals) {
        List<int[]> ans = new ArrayList<>();
        int[][] nullAns = new int[0][];
        Arrays.sort(intervals, (a, b) -> {
            if (a[0] != b[0]) {
                return a[0] - b[0];
            } else {
                return a[1] - b[1];
            }
        });
        if (intervals.length == 0) {
            return nullAns;
        }
        for(int i =0, len = intervals.length; i < len; ++i) {
            if(i>0) {
                if (intervals[i - 1][0] != intervals[i][0] && intervals[i][0] <= intervals[i - 1][1]) {
                    ans.add(new int[]{intervals[i - 1][0], intervals[i][1]});
                }
                if (intervals[i][0] == intervals[i - 1][0]) {
                    while (intervals[i][0] == intervals[i + 1][0]) {
                        ++i;
                    }
                    ans.add(new int[]{intervals[i][0], intervals[i][1]});
                } else {
                    ans.add(new int[]{intervals[i][0], intervals[i][1]});
                }
            }else {
                ans.add(new int[]{intervals[i][0], intervals[i][1]});
            }
        }
        return ans.toArray(new int[ans.size()][]);
    }

    public static void main(String[] args) {
        Merge_56 m = new Merge_56();
        int[][] intervals = {{1,3},{2,6},{8,10},{15,18}};
        System.out.println(Arrays.deepToString(m.merge(intervals)));
    }
}
