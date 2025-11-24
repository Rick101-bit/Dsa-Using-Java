import java.util.HashMap;

public class simple {
    static void hashmap() {
        // syntax
        HashMap<String, Integer> obj = new HashMap<>();
        // put element in the hashmap
        obj.put("rick", 12);
        obj.put("anuskha", 15);
        obj.put("rimpa", 16);
        obj.put("rina", 24);
        obj.put("saya", 25);
        //get element of the key 
        System.out.println( obj.get("rick"));
        //updating a key value from the hashmap
        obj.put("rick", 18);
        System.out.println(obj.get("rick"));
        //removing a pair of hashmap, it also return the value of that pair if exixt, or return null if 
        //does not exists
         System.out.println(obj.remove("rick"));
         System.out.println(obj.remove("ri", 56));
         //to check that key is present or not
         System.out.println(obj.containsKey("rick"));
         // put a new entriy  alsp check that already that key present or not 
         obj.putIfAbsent("yashika", 53);
         obj.putIfAbsent("rina", 45);
         //get all kleys from the obj
         for(String i :obj.keySet()){
            System.out.println(i);
         }
         //get all values from the obj
         for(Integer i:obj.values()){
            System.out.println(i);
         }
         //return all entries
         System.out.println(obj.entrySet());
         //print allentry set
         for(var e:obj.entrySet()){
            System.out.printf("age of %s is %d\n",e.getKey(),e.getValue());
         }
    }

    public static void main(String[] args) {
        hashmap();

    }
}