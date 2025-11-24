public class linkedlist {
    public static class node{
        int data;
        node next;
        node(int a){
            this.data =a;
        }
    }
   
    public static class LinkedList{
        node head=null;
        node tail =null;
        void insertAtEnd(int a){
            node temp =new node(a);
            if(head == null){
                head =temp;
            }
            else{
                tail.next =temp;
            }
            tail =temp;
        }
        void displayR(){
            node temp =head;
            while(temp != null){
                System.out.println(temp.data);
                temp =temp.next;
            }
        }
         int size(){
            node temp =head;
            int count = 0;
            while(temp != null){
                count++;
                temp = temp.next;
            }
            return count;
        
        }
        int returnNode(int n){
            node temp =head;
            int m = (size() -n)+1;
            for(int i =0;i<m-1;i++){
                temp =temp.next;
            }
            return temp.data;

        }
    }
    public static void main(String[] args) {
        LinkedList ll =new LinkedList();
        ll.insertAtEnd(2);
        ll.insertAtEnd(3);
        ll.insertAtEnd(4);
        ll.insertAtEnd(5);
        ll.displayR();
        
    }
    
}
