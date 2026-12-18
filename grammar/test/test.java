package test;

import java.util.*;



public class test {

}

class Solution {
    public String minWindow(String s, String t) {
        Map<Character, Integer> has = new HashMap<>();
        for(int i=0;i<t.length();i++) has.put(t.charAt(i), has.getOrDefault(t.charAt(i), 0) + 1);

        Map<Character, Integer> cur = new HashMap<>();
        Queue<Integer> q = new LinkedList<>();   // 存窗口内字符的下标

        int need = has.size();   // 还差几种字符没凑够
        int minLen = Integer.MAX_VALUE;
        int Start = 0;

        for(int j=0;j<s.length();j++)
        {
            char c=s.charAt(j);
            q.add(j); cur.merge(c, 1, Integer::sum);

            if(has.containsKey(c) && cur.get(c).equals(has.get(c)))  need--;

            while(need==0) {
                int left = q.peek();
                int len = j - left + 1;
                if (len < minLen) {
                    minLen=len;
                    Start = left;
                }

                int headidx = q.poll();
                char head = s.charAt(headidx);
                cur.merge(head, -1, Integer::sum);

                if (has.containsKey(head) && cur.get(head) < has.get(head)) need++;
            }
        }
        return minLen == Integer.MAX_VALUE ? "" : s.substring(Start, Start + minLen);
    }
}
