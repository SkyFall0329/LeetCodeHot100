import java.util.ArrayList;
import java.util.Arrays;

public class MoveZeroes_283 {
    public void moveZeroes(int[] nums) {
        ArrayList<Integer> list = new ArrayList<>();
        int cnt = 0;
        for (int num : nums) {
            if (num != 0) {
                list.add(num);
            }else {
                cnt++;
            }
        }
        for(int c= cnt;c>0;c--){
            list.add(0);
        }
        nums = list.stream().mapToInt(Integer::intValue).toArray();
        System.out.println(Arrays.toString(nums));
    }
    public static void main(String[] args) {
        MoveZeroes_283 moveZeroes = new MoveZeroes_283();
        moveZeroes.moveZeroes(new int[] {0,1,0,3,12});
    }
}
