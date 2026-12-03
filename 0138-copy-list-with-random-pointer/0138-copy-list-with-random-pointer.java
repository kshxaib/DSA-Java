class Solution {
    public Node copyRandomList(Node head) {
        Map<Node, Node> map = new HashMap<>();
        
        Node temp = head;
        while(temp != null){
            Node copyNode = new Node(temp.val);
            map.put(temp, copyNode);

            temp = temp.next;
        }

        temp = head;
        while(temp != null){
            Node copiedNode = map.get(temp);
            copiedNode.next = map.get(temp.next);
            copiedNode.random = map.get(temp.random);

            temp = temp.next;
        }

        return map.get(head);
    }
}