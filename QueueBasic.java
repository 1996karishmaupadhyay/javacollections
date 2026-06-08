import java.util.*;

public class QueueBasic {
    public static void main(String[] args){
        //initialize a queue
        int[] arr={1,2,4,6};
        Queue<Integer> q=new LinkedList<>();
        Queue<Integer>q1=new PriorityQueue<>();

for(int i=0;i<arr.length;i++){
q.add(arr[i]);//jb queue full ho to exception err deta h
}
System.out.println("Printing q by passing arr");
System.out.println(q);
for(int num : arr){
    q1.offer(num);//jab queue full ho to exception error ki jgh false return krta h 
}
System.out.println("printing q1 with arr");
System.out.println(q1);
System.out.println(q.poll());//first out

System.out.println(q1.remove());
//q.poll();    // empty ho to null
//q.remove();  // empty ho to exception


System.out.println(q);
System.out.println(q.peek());//give first element of 
System.out.println(q.element());
//q.peek();      // empty ho to null
//q.element();   // empty ho to exception
System.out.println(q);
System.out.println(q1.size());
System.out.println(q1.isEmpty());//return true if queue is empty else return false
System.out.println(q1.contains(4));//return true if value available in queue else return false
q.clear();//remove all the element
System.out.println(q);

//print queue
while(!q1.isEmpty()){
    System.out.print(q1.poll() + " ");
}

    }
}
