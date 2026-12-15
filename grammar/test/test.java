package test;

import java.util.Scanner;

public class test {
    public String convert(String s, int numRows) {
        if (numRows==1 || numRows>=s.length()) return s;

        StringBuilder [] rows = new StringBuilder[numRows];
        int row=0; int dir=1;

        for(char c : s.toCharArray())
        {
            rows[row].append(c);

            if(row==0) dir=1;
            else if(row==numRows-1) dir=-1;

            row+=dir;
        }

        StringBuilder sb=new StringBuilder();
        for(StringBuilder ss : rows) sb.append(ss);
        return sb.toString();
    }
}