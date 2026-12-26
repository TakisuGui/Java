package test;

import org.w3c.dom.ls.LSException;
import org.w3c.dom.ls.LSInput;

import java.util.*;



public class test {

}





 class ListNode {
     int val;
     ListNode() {};
     ListNode next;
   ListNode(int val) { this.val = val; }
     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 }


class Solution {
    public ListNode partition(ListNode head, int x) {
        ListNode largelist=new ListNode();
        ListNode smalllist=new ListNode();
        ListNode a=largelist,b=smalllist;

        if(head==null) return head;
        ListNode p=head;
        while (p!=null)
        {
            if(p.val<x)
            {
                ListNode cur=new ListNode(p.val);
                b.next=cur;
                b=cur;
            }
            else
            {
                ListNode cur=new ListNode(p.val);
                a.next=cur;
                a=cur;
            }
            p=p.next;
        }



        b.next=largelist.next;
        return smalllist.next;
    }
}