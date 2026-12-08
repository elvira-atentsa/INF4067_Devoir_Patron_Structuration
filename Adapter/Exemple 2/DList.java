public class DList
{
    public static class DNode {
        Object data;
        DNode prev;
        DNode next;

        public DNode(Object data) {
            this.data = data;
        }
    }

    private DNode head;
    private DNode tail;

    public void insertHead(Object o) {
        DNode newNode = new DNode(o);
        if (head == null) {
            head = tail = newNode;
        } else {
            newNode.next = head;
            head.prev = newNode;
            head = newNode;
        }
    }

    public void insertTail(Object o) {
        DNode newNode = new DNode(o);
        if (tail == null) {
            head = tail = newNode;
        } else {
            newNode.prev = tail;
            tail.next = newNode;
            tail = newNode;
        }
    }

    public Object removeHead() {
        if (head == null) {
            return null;
        }
        Object value = head.data;
        if (head == tail) {
            head = tail = null;
        } else {
            head = head.next;
            head.prev = null;
        }
        return value;
    }

    public Object removeTail() {
        if (tail == null) {
            return null;
        }
        Object value = tail.data;
        if (head == tail) {
            head = tail = null;
        } else {
            tail = tail.prev;
            tail.next = null;
        }
        return value;
    }

    public Object getHead() {
        return (head != null) ? head.data : null;
    }

    public Object getTail() {
        return (tail != null) ? tail.data : null;
    }

    public void insert(DNode pos, Object o) {
        if (pos == null) {
            insertTail(o);
            return;
        }
        DNode newNode = new DNode(o);
        newNode.next = pos.next;
        newNode.prev = pos;
        if (pos.next != null) {
            pos.next.prev = newNode;
        } else {
            tail = newNode;
        }
        pos.next = newNode;
    }

    public void remove(DNode pos) {
        if (pos == null) {
            return;
        }
        if (pos == head) {
            removeHead();
            return;
        }
        if (pos == tail) {
            removeTail();
            return;
        }
        if (pos.prev != null) {
            pos.prev.next = pos.next;
        }
        if (pos.next != null) {
            pos.next.prev = pos.prev;
        }
    }
}