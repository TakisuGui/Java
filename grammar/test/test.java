package test;

import java.util.*;

java.util.ArrayDeque;

public class test {
    class Solution {
        public int minSubArrayLen(int target, int[] nums) {
            int n= nums.length;
            Arrays.sort(nums);
            Queue<Integer> q = new ArrayDeque<>(); int sum=0;
            int ans=n+1;
            for(int i=0;i<n;i++)
            {
                q.offer(i); sum+=nums[i];
                if(sum==target) ans=Math.min(ans,q.size());
                else if(sum>target)
                {
                    int out=q.poll();
                    sum-=out;
                }
            }

            return ans>n ? 0 : ans;
        }
    }
}


class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int n= nums.length;
        Queue<Integer> q = new ArrayDeque<>(); int sum=0;
        int ans=n+1;
        for(int i=0;i<n;i++)
        {
            q.offer(nums[i]); sum+=nums[i];
            if(sum==target) ans=Math.min(ans,q.size());
            while(sum>target)
            {
                int out=q.poll();
                sum-=out;
            }
        }

        return ans>n ? 0 : ans;
    }
}