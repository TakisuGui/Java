package test;

import java.util.*;



public class test {

}

class Solution {
    public String simplifyPath(String path) {
        String[] parts = path.split("/");
        Deque<String> st=new ArrayDeque<>();

        for(String part : parts)
        {
            if(part.isEmpty()||part.equals(".")) continue;
            else if(part.equals(".."))
            {
                if(!st.isEmpty()) st.pollLast();
            }
            else st.addLast(part);
        }
        StringBuilder sb = new StringBuilder();
        for(String d : st)
        {
            sb.append("/").append(d);
        }
        return sb.length() == 0 ? "/" : sb.toString();
    }
}