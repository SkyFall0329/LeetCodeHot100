import java.util.Arrays;

public class Rotate_189 {
    public void rotate(int[] nums, int k) {
        k %= nums.length;
        int[] ans1 = Arrays.copyOfRange(nums, nums.length - k, nums.length);
        int[] ans2 = Arrays.copyOfRange(nums, 0, nums.length - k);

        // 拼接成一个新的完整数组
        int[] rotated = new int[nums.length];
        System.arraycopy(ans1, 0, rotated, 0, ans1.length);
        System.arraycopy(ans2, 0, rotated, ans1.length, ans2.length);

        // 把 rotated 覆盖回 nums
        System.arraycopy(rotated, 0, nums, 0, nums.length);
    }

    public static void main(String[] args) {
        Rotate_189 r = new Rotate_189();
        r.rotate(new int[]{-1, -100, 3, 99},3);

    }
}
