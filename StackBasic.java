import java.util.*;
public class StackBasic {
    public static void main(String args[]){
        int [] arr={2,3,4,2,3,4};
        Stack<Integer> st=new Stack<>();//created a integer stack
        for(int i=0;i<arr.length;i++){
            st.push(arr[i]);//pushing array element in stacks
        }
          System.out.println(st.peek()+"peek element");
        System.out.println(st);//printing stack
        System.out.println(st.search(9) +  " search 9");//search from righjt side and return elements position if element is not found then return -1;
       System.out.println(st.size());//return size of stack
        while(!st.isEmpty()){
           System.out.println(st.pop());//pop element from top to bottom
           
        }
        System.out.println(st);//return empty stack
        
    }
}
