package org.example.list;

import java.util.LinkedList;

public class list {

    private Node currentNode;
   private Node Start;

    //add
    public void add(int i){
     var newNode = new Node(i);

     if(currentNode != null)
         currentNode.next = newNode;



     if(Start == null)
         Start = currentNode;

        currentNode = newNode;

    }

    //get index
    public int get(int index){
        return currentNode.value;

    }


    //Class node
    class Node {
        public int value;
        public Node next;

        public Node(int value){
            this.value = value;
        }
    }

}
