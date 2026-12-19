package test;

import java.util.*;



public class test {

}

class Solution {
    public void setZeroes(int[][] matrix) {
        int m = matrix.length;
        int n = matrix[0].length;

        List<Integer> list_x = new ArrayList<>();
        List<Integer> list_y = new ArrayList<>();

        for(int i=0;i<m;i++)
        {
            for(int j=0;j<n;j++)
            {
                if(matrix[i][j]==0)
                {
                    list_x.add(j);
                    list_y.add(i);
                }
            }
        }

        for(int v : list_x)
        {
            for(int k=0;k<m;k++) matrix[k][v]=0;
        }
        for(int v : list_y)
        {
            for(int k=0;k<n;k++) matrix[v][k]=0;
        }
    }
}
