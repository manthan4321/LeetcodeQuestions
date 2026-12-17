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
    public ListNode deleteDuplicates(ListNode head) {
        if(head==null) return null;
        LinkedHashMap<Integer,Integer>map=new LinkedHashMap<>();
        ListNode dummy=new ListNode(-1);
        ListNode t=dummy;
        ListNode temp=head;
        while(temp!=null){
            map.put(temp.val,map.getOrDefault(temp.val,0)+1);
            temp=temp.next;
        }

        for(int ele:map.keySet()){
            if(map.get(ele)==1){
                ListNode nn=new ListNode(ele);
                t.next=nn;
                t=nn;
            }
        }
        return dummy.next;
        
    }
}