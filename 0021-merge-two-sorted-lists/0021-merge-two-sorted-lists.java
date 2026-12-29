class Solution {
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        if(list1 == null && list2 == null) {
            return null;
        } 
        ListNode newNode = new ListNode();
        ListNode curNode = newNode;
        while(list1 != null || list2!= null) {
            boolean bool = false; // when true use a.val, when false use b.val
            if(list2 == null) {
                bool = true;
            } else if(list1 == null) {
                bool = false;
            } else if(list1.val <= list2.val) {
                bool = true;
            } else {
                bool = false;
            }
            if(bool) {
                curNode.val = list1.val;
                if(list1.next != null) { 
                    list1 = list1.next; 
                    
                } else {
                    list1 = null;
                }
            } else {
                curNode.val = list2.val;
                if(list2.next != null) {
                    list2 = list2.next;
                } else {
                    list2 = null;
                }
            }
            if(list1 != null || list2!= null) {
                curNode.next = new ListNode(-1);
                curNode = curNode.next;
            }
        }
        return newNode;
    }
}