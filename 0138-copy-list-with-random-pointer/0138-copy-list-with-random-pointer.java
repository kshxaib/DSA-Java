class Solution {
    public Node copyRandomList(Node head) {
        if(head == null){
            return head;
        } 

        insertCopyInBetween(head);
        connectRandomPointers(head);
        return extractCopiedList(head);        
    }

    public void insertCopyInBetween(Node head){
        Node curr = head;

        while(curr != null){
            Node nextNode = curr.next;
            Node copyNode = new Node(curr.val);

            curr.next = copyNode;
            copyNode.next = nextNode;

            curr = nextNode;
        }
    }

    public void connectRandomPointers(Node head){
        Node curr = head;

        while(curr != null){
            Node copiedNode = curr.next;

            if(curr.random != null){
                copiedNode.random = curr.random.next;
            } else {
                copiedNode.random = null;
            }

            curr = curr.next.next;
        }
    }

    public Node extractCopiedList(Node head){
        Node dummy = new Node(-1);
        Node dTemp = dummy;

        Node curr = head;
        while(curr != null){
            dTemp.next = curr.next;
            dTemp = dTemp.next;

            curr.next = curr.next.next;
            curr = curr.next;
        }

        return dummy.next;
    }
}