public class palindromdoubly {
    public static class node{
        int data;
        node next;
        node prev;
        node(int data){
            this.data =data;
        }
    }
    public static class doublylinkedlist {
        node head =null;
        node tail =null;
        void insertatend(int data){
            node temp =new node(data);
            if(head ==null){
                head = temp;
            }
            else{
                tail.next = temp;
                temp.prev =tail;

            }
            tail =temp;

        }
        void displayf(){
            node temp =head;
            while(temp != null){
                System.out.println(temp.data);
                temp =temp.next;
            }
        }
        void displayb(){
            node temp =tail;
            while(temp != null){
                System.out.println(temp.data);
                temp =temp.prev;
            }
        }
        void checkpalindrome(){
            node temp1 =head;
            node temp2 =tail;
            while(temp1 != null){
                if(temp1.data != temp2.data){
                    System.out.println("not palindrome");
                    return ;
                }
                 temp1 =temp1.next;
                temp2 =temp2.prev;
                }
                    System.out.println("palindrome");
                    
            }           
                    
        
               
               
            
           
        
    
        
    }
    public static void main(String[] args) {
        doublylinkedlist ll =new doublylinkedlist();
        ll.insertatend(2);
        ll.insertatend(3);
        ll.insertatend(4);
        ll.insertatend(3);
        ll.insertatend(2);
        ll.displayf();
        System.out.println();
        ll.displayb();
        ll.checkpalindrome();
        
    }

    
}
