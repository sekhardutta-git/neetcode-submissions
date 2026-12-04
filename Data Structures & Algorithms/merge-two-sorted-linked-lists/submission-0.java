/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */

class Solution {
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        if(list1==null) return list2;
if(list2==null) return list1;
        ListNode head = null;
         ListNode headTem = null;
        while(list1!=null && list2!=null){
            ListNode curr = null;
            if(list1.val<=list2.val){
                curr = list1;
                list1 = list1.next;
            }else{
                curr = list2;
                list2 = list2.next;
            }

             if(head == null){
                    head = curr;
                }else{
                    headTem.next = curr;
                }
                headTem = curr;
              
        }
   if (list1 == null){
       headTem.next = list2;
   }else{
     headTem.next = list1;
   }
return head;
    }
}