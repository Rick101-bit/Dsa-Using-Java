import java.util.LinkedList;

public class hashmapImplementation {
    static class  MyHashMap<k,v> {
        public static final int DEFAULT_CAPACITY =4;
        public static final Float DEFAULT_LOAD_FACTOR =0.75f;
        private LinkedList<node>[] buckets  ;
        private int n;
        private class  node {
            k key;
            v value;
            node(k key,v value){
                this.key =key;
                this.value =value;
            }   
        }
        private void initBuckets(int n){
            buckets =new LinkedList[n];
            for(int i =0;i<buckets.length;i++){
                buckets[i]= new LinkedList<>();
            }

        }
        private int serachBucket(LinkedList<node> ll, k key){
            for(int i =0;i<ll.size();i++){
                if(ll.get(i).key.equals(key)){
                    return i;
                }
            }
            return -1;
        }
        public MyHashMap(){
            initBuckets(DEFAULT_CAPACITY);
        }
        public int size(){//return the number of entries of the map
                return n;
        }
        private int hashFunc(k key){
            int hc =key.hashCode();
            return Math.abs(hc)%buckets.length;
        }
        public void put(k key, v value){//insertion or update
            int bi = hashFunc(key);
            //this is the cuurent linkeist of that buckets , means slot of the  bucket array 
            LinkedList<node> currentbucket =buckets[bi];
            int ei =serachBucket(currentbucket,key);
            if(ei== -1){//means key doesnot exisrt and we have to create the node and add it in the linkedlist
                node Node =new node(key,value);
                currentbucket.add(Node);
                n++;
            }
            else{
                node currnode= currentbucket.get(ei);
                currnode.value =value;
            }
            if(n>=buckets.length * DEFAULT_LOAD_FACTOR){
                rehash();
            }
        }
        private void rehash(){
            LinkedList<node>[] oldcbuckets = buckets;
            initBuckets(oldcbuckets.length *2);
            n =0;
            for(var bucket:oldcbuckets){
                for(var node :bucket){
                    put(node.key,node.value);
                }
            }
        }
        public v get(k key){
            int bi =hashFunc(key);
            LinkedList<node> currentbuck =buckets[bi];
            int ei =serachBucket(currentbuck, key);
            if(ei != -1){//if exist 
                node currNode =currentbuck.get(ei);
                return currNode.value;
            }
            //if doesnot exist
            return null;
        }
        public v remove(k key){
            int bi =hashFunc(key);
            LinkedList<node> cuurentbucket =buckets[bi];
            int ei =serachBucket(cuurentbucket, key);
            if(ei != -1){
                node currNode =cuurentbucket.get(ei);
                v val =currNode.value; 
                cuurentbucket.remove(ei);
                n--;
                return val;
            }
            return null;
        }
        
    }
    public static void main(String[] args) {
        MyHashMap<String,Integer> mp =new MyHashMap<>();
        System.out.println("testing start");
        mp.put("a", 1);
        mp.put("b", 2);
        mp.put("c", 3);
        mp.put("d", 4);
        mp.put("e", 5);
        System.out.println("testing result print");
        System.out.println( mp.size());
        //updaation process
        mp.put("c", 31);
        System.out.println("after update the size is "+mp.size());
        System.out.println("getting element");
        System.out.println(mp.get("a"));
        System.out.println(mp.get("b"));
        System.out.println(mp.get("c"));
        System.out.println("after getting the sizeof the hashmap is"+mp.size());
        mp.remove("a");
        System.out.println("after removing the entry the size is "+mp.size() );
        
    }
    
}
