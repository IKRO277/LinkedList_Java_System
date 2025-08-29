package structures;

public class Node<T> {
    private T element;
    private Node nextNode;

    public Node(T element) {
        this.element = element;
        this.nextNode = null;
    }

    public T getElement() {
        return element;
    }

    public void setElement(T element) {
        this.element = element;
    }

    public Node getNextNode() {
        return nextNode;
    }

    public void setNextNode(Node nextNode) {
        this.nextNode = nextNode;
    }

    @Override
    public String toString() {
        return "No{" +
                "element=" + element +
                '}';
    }

    public String toStringEncadeado() {
        StringBuilder sb = new StringBuilder();
        sb.append("No{" +
                "element=" + element +
                '}');
        if(nextNode != null){
            sb.append("->").append(nextNode.toString());
        } else {
            sb.append("->null");
        }
        return sb.toString();
    }
}
