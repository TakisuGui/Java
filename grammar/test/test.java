package test;

import java.util.*;



public class test {

}



 class ListNode {
    int val;
    ListNode next;
   ListNode() {}
  ListNode(int val) { this.val = val; }
    ListNode(int val, ListNode next) { this.val = val; this.next = next; }
}


class Solution {
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        StringBuilder cur1=new StringBuilder(String.valueOf(l1.val));
        StringBuilder cur2=new StringBuilder(String.valueOf(l2.val));
        ListNode a=l1,b=l2;
        while(a.next!=null)
        {
            a=a.next;
            cur1.append(a.val);
        }
        while(b.next!=null)
        {
            b=b.next;
            cur2.append(b.val);
        }

        cur1.reverse(); cur2.reverse();

        Integer x=Integer.parseInt(String.valueOf(cur1));
        Integer y=Integer.parseInt(String.valueOf(cur2));
        int z=x+y;
        StringBuilder cur3=new StringBuilder(String.valueOf(z));
        cur3.reverse();

        ListNode ans=new ListNode();
        ListNode p=ans;
        for(int i=0;i<cur3.length();i++)
        {
            p.val=cur3.charAt(i);
            ListNode nx=new ListNode();
            p.next=nx;
            p=nx;
        }
        return ans;
    }
}