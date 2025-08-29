package structures;

public class LinkedList<T> {
    private Node<T> tail;

    public LinkedList() {
        this.tail = null;
    }

    private Node<T> getNode(int index) {

        validateIndex(index);

        Node<T> actualNode = tail;
        Node<T> returnNode = null;

        for (int i = 0; i <= index; i++) {
            returnNode = actualNode;
            actualNode = actualNode.getNextNode();
        }
        return returnNode;
    }

    public T get(int index) {
        return getNode(index).getElement();
    }

    private void validateIndex(int index) {
        if(index >= size()) {
            int lastIndex = size() - 1;
            throw new IndexOutOfBoundsException("This index " + lastIndex + " dont't exists");
        }
    }

    public int size() {

        int sizeList = 0;
        Node<T> actualNode = tail;

        while (actualNode != null) {
            sizeList++;
            if(!(tail.getNextNode() == null)){
                actualNode = actualNode.getNextNode();
            } else break;
        }

        return sizeList;
    }

    public void add(T element) {
        Node<T> newNode = new Node<>(element);
        if(isEmpty()){
            tail = newNode;
            return;
        }
        Node<T> actualNode = tail;
        for (int i = 0; i < size() - 1; i++) {
            actualNode = actualNode.getNextNode();
        }
        actualNode.setNextNode(newNode);
    }

    public T remove(int index) {
        validateIndex(index);
        Node<T> actualNode = this.getNode(index);
        if(index == 0) {
            tail = actualNode.getNextNode();
            return actualNode.getElement();
        }
        Node<T> previousNode = getNode(index - 1);
        previousNode.setNextNode(actualNode.getNextNode());
        return actualNode.getElement();
    }

    public boolean isEmpty(){
        return tail == null;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        Node<T> actualNode = tail;
        for (int i = 0; i <= size() - 1; i++) {
            sb.append("Node{element=");
            sb.append(actualNode.getElement());
            sb.append("}-->");
            actualNode = actualNode.getNextNode();
        }
        sb.append("null");
        return sb.toString();
    }
}
