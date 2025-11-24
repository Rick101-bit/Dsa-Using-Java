public class reverse {
    public   class node{
        int data;
        node next;
        node(int data){
            this.data = data;
        }

    }
    public   class linkedList{
        node head;
        node tail;
        void insertAtEnd(int data){
            node temp =new node(data);
            if (head == null) {
                head =temp;
                
            }
            else{
                tail.next =temp;
            }
            tail =temp;

        }
        void displayR(){
            node temp =head;
            while (temp != null) {
                System.out.println(temp.data);
                temp = temp.next;
                
            }
        }
        void reverseList(){
            node newhead;
            while (head != null) {
                
            }
        }



    }
    public static void main(String[] args) {
        reverse r =new reverse();
        linkedList ll =r.new linkedList();
        ll.insertAtEnd(2);
        ll.insertAtEnd(3);
        ll.insertAtEnd(4);
        ll.insertAtEnd(5);
        ll.insertAtEnd(6);
        ll.displayR();
        ll.reverseList();
        
    }
    
}
