import java.util.Arrays;
class _73SetZeroes {
    public static void main(String[] args) {
        int[][] matrix = {
                {1, 1, 1},
                {1, 0, 1},
                {1, 1, 1}
        };

        _73SetZeroes obj = new _73SetZeroes();
        obj.setZeroes(matrix);

        System.out.println("Matrix after setting zeroes:");
        for (int[] row : matrix) {
            System.out.println(Arrays.toString(row));
        }
    }
    public void setZeroes(int[][] matrix) {
        int m=matrix.length;
        int n=matrix[0].length;

        boolean flag= false;

        for(int i=0; i<m;i++){
            if(matrix[i][0]==0){
                flag=true;
            }
            for(int j=1;j<n;j++){
                if(matrix[i][j]==0){
                    matrix[i][0]=matrix[0][j]=0;
                }
            }
        }
        for(int i=m-1;i>=0;i--){
            for(int j=n-1;j>0;j--){
                if(matrix[i][0]==0 || matrix[0][j]==0){
                    matrix[i][j]=0;
                }
            }
            if(flag==true){
                matrix[i][0]=0;
            }
        }
    }
}
