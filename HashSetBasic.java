import java.util.*;
public class HashSetBasic {
    public static void main(String[] args){
        int [] arr={2,33,33,4,33,65};
        HashSet<Integer> hs=new HashSet<>();
        for(int num: arr){
            hs.add(num);
        }
        System.out.println(hs);
    }
}
