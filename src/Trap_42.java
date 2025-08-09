import java.util.Arrays;

public class Trap_42 {
    public int trap(int[] height) {
        int ans = 0;
        int[] pre_Max = new int[height.length];
        int[] suf_Max = new int[height.length];
        pre_Max[0] = height[0];
        for (int i = 1 ; i<height.length ; i++) {
            pre_Max[i] =  Math.max(pre_Max[i-1], height[i]);
        }
        suf_Max[height.length-1] = height[height.length-1];
        for (int i = height.length - 2 ; i>=0; i--) {
            suf_Max[i] =  Math.max(suf_Max[i+1], height[i]);
        }
        for(int i = 0 ; i<height.length ; i++) {
            int temp = Math.min(pre_Max[i],suf_Max[i]) - height[i];
            if (temp>0){
                ans += temp;
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        Trap_42 trap = new Trap_42();
        System.out.println(trap.trap(new int[]{4,2,0,3,2,5}));
    }
}
