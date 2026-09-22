class Solution {

    public ListNode reverse(ListNode head) {
        ListNode curr = head;
        ListNode prev = null;

        while (curr != null) {
            ListNode next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }

        return prev;
    }

    public ListNode reverseKGroup(ListNode head, int k) {
        ListNode curr = head;
        ListNode prev = null;
        ListNode ans = null;

        while(curr!=null){
            ListNode grpHead = curr;

            for(int i=1;i<k&& curr!=null;i++){
                curr = curr.next;
            }

            if(curr==null){
                if(prev!=null){
                    prev.next=grpHead;
                }
                break;
            }

            ListNode nextGrp = curr.next;
            curr.next = null;

            ListNode reverseHead = reverse(grpHead);

            if(ans==null){
                ans = reverseHead;
            }else{
                prev.next=reverseHead;
            }

            prev = grpHead;
            curr = nextGrp;

        }
        return ans;
    }
}