public class Rotate_48 {
    public void rotate(int[][] matrix) {
        int left = 0;
        int right = matrix.length-1;
        while(left<right){
            for(int i =0 ;i<right-left;i++){
                int top = left, buttom = right;
                int Topleft = matrix[top][left+i];
                matrix[top][left+i] = matrix[buttom-i][left];
                matrix[buttom-i][left] = matrix[buttom][right-i];
                matrix[buttom][right-i] = matrix[top+i][right];
                matrix[top+i][right] = Topleft;
            }
            ++left;
            --right;
        }
    }
}
