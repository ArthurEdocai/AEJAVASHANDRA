public class List {
    private Node currentNode;
    private int size;
    private Node startNode;


    private static class Node {
        int value;
        Node next;


        Node(int value) {
            this.value = value;
            this.next = null;
        }
    }


    public void add(int i) {

        var newNode = new Node(i);


        if (currentNode != null) {
            currentNode.next = newNode;
        }


        if (startNode == null) {
            startNode = newNode;
        }


        currentNode = newNode;
        size++;
    }


    public int get(int index) {


        Node tempNode = startNode;
        for (int j = 0; j < index; j++) {
            tempNode = tempNode.next;
        }

        return tempNode.value;
    }







    public int size() {
        return size;
    }
}

