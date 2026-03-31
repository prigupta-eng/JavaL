public class Node <T >{
    private T data;
    private Node<T> next;
    private Node<T> prev;

    public Node(T data){
        this.data = data;
    }

    public T getData(){
        return this.data;
    }

    public void setData(T data){
        this.data = data;
    }

    public Node<T> getNext() {
        return next;
    }
    public void setNext(Node<T> next){
        this.next = next;
    }
    public Node<T> getPrev(){
        return  prev;
    }
    public void setPrev(Node<T> prev){
        this.prev = prev;
    }

}
private static void printList(Node<Integer> head) {
    Node<Integer> temp = head;
    while (temp != null) {
        System.out.println(temp.getData());
        temp = temp.getNext();
    }
}

void main() {
    Node<Integer> head = new Node<>(0);
    Node<Integer> first = new Node<>(1);
    head.setNext(first);
    first.setPrev((head));
    first.setNext(new Node<>(2));
    Node<Integer> second = first.getNext();
//    printList(head);
    second.setPrev(first);
    System.out.println(head.getData());
}
