public class Stack{
    private static class Node{
        int data;
        Node next;
        Node (int data){
            this.data = data;
            this.next = null;
        }
    }
    private Node top;

    public void push(int value){
        Node newNode = new Node(value);
        newNode.next = top;
        top = newNode;
    }
    public int pop(){
        if (isEmpty()){
            throw new RuntimeException("Стек пуст!");
        }
        int value = top.data;
        top = top.next;
        return value;
    }
    public boolean isEmpty(){
        return top == null;
    }
   public void clear(){
        top = null;
    }
    public static void main (String[] args){
        Stack stack = new Stack();
        stack.push(11);
        stack.push(22);
        stack.push(33);
        System.out.println(stack.pop());
        System.out.println(stack.pop());
        System.out.println(stack.isEmpty());
        stack.clear();
        System.out.println(stack.isEmpty());
    }
}