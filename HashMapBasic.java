import java.util.*;
public class HashMapBasic{
    public static void main(String args[]){
        int[] arr={2,3,5,7,9};
        //creating a int key and int value type hashmap
        HashMap <Integer,Integer> mp=new HashMap<>();
        //putting key and value in map
        for(int i=0;i<arr.length;i++){
            mp.put(i,arr[i]);//adding index as a key and element as a value of that index

        }
        System.out.println(mp);//return key value pair as a object
        System.out.println(mp.get(2));//gey the value of key=2
        System.out.println(mp.getOrDefault(2,7)); //if key is presen then give its value otherwise give the default value we added
        System.out.println(mp.containsKey(2));//if key exist return true else false
        System.out.println(mp.containsValue(10));//if value exist return true else false
        System.out.println(mp.remove(1));//remove the key and its value from mp
        System.out.println(mp);
        System.out.println(mp.size());//return length of mp
        System.out.println(mp.isEmpty());//return true if map is empty else false 
        System.out.println(mp.keySet());//return all key
        System.out.println(mp.values());//return all values
        System.out.println(mp.entrySet());//return all key value pair in an array
        System.out.println(mp.putIfAbsent(10,67));//if key is absent then add this as a key and value
       System.out.println(mp.putIfAbsent(0,67));//this will not add because key already exists
        System.out.println(mp);
               mp.clear();//remove ALL key and values
       System.out.println(mp);

    }
}