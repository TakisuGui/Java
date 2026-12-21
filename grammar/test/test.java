package test;

import java.util.*;



public class test {

}

class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String,List<String>> has=new HashMap<>();
        for(String ss : strs)
        {
            char[] s=ss.toCharArray();
            Arrays.sort(s);
            String cur=new String(s);
            has.computeIfAbsent(cur, k -> new ArrayList<>())
                    .add(ss);
        }
        return new ArrayList<>(has.values());
    }
}