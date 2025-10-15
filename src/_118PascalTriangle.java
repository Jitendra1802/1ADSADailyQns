import java.util.*;

public class _118PascalTriangle {
    public static void main(String[] args) {
        _118PascalTriangle obj = new _118PascalTriangle();
        int numRows = 5;

        List<List<Integer>> result = obj.generate(numRows);

        // Print Pascal's Triangle
        for (List<Integer> row : result) {
            System.out.println(row);
        }
    }

    public List<List<Integer>> generate(int numRows) {
        List<List<Integer>> ans = new ArrayList<>();

        for (int i = 0; i < numRows; i++) {
            ans.add(new ArrayList<Integer>());
            for (int j = 0; j <= i; j++) {
                if (j == 0 || j == i) {
                    ans.get(i).add(1); // first and last element = 1
                } else {
                    int val = ans.get(i - 1).get(j - 1) + ans.get(i - 1).get(j);
                    ans.get(i).add(val); // sum of two numbers above
                }
            }
        }
        return ans;
    }
}
