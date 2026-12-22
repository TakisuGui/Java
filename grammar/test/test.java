package test;

import java.util.*;



public class test {

}

class Solution {
    public List<String> summaryRanges(int[] nums) {
        List<String> ans=new ArrayList<>();
        for(int i=0;i<nums.length;)
        {
            int cur=nums[i];
            while(i!=nums.length-1 && nums[i+1]==cur+1)
            {
                i++;
            }
            if(cur!=i)ans.add(cur+"->"+i);
            else ans.add(String.valueOf(i));
            i++;
        }
        return ans;
    }
}