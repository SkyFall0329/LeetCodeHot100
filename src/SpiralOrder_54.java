import java.util.ArrayList;
import java.util.List;

public class SpiralOrder_54 {
    public List<Integer> spiralOrder(int[][] matrix) {
        int left = 0, right = matrix[0].length , top = 0, buttom = matrix.length;
        List<Integer> ans = new ArrayList<>();
        while(left < right && top < buttom){
            for(int i = left; i < right; ++i){
                ans.add(matrix[top][i]);
            }
            ++top;
            if(top>=buttom){
                break;
            }
            for(int j = top; j < buttom; ++j){
                ans.add(matrix[j][right-1]);
            }
            --right;
            if(left>=right){
                break;
            }
            for(int k = right-1; k>=left;k--){
                ans.add(matrix[buttom-1][k]);
            }
            --buttom;
            if(buttom <= top){
                break;
            }
            for(int l = buttom-1; l>=top; l--){
                ans.add(matrix[l][left]);
            }
            ++left;
            if(left>=right){
                break;
            }

        }
        return ans;
    }
}
