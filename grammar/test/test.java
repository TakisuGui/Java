package test;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class test {
    class Solution {
        public boolean isSubsequence(String s, String t) {
            int n=s.length(),m=t.length();
            int i=0;

            for(int j=0;j<m;j++)
            {
                if(s.charAt(i)==t.charAt(j)) i++;
                if(i==n-1) break;
            }

            return i==n-1;
        }
    }
}