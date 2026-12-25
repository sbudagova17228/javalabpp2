package collections;
import java.util.LinkedList;
import java.util.Queue;

public class QueueDemo {
    public static void main(String[] args) {
        Queue<Integer> breadQueue = new LinkedList<>();
        breadQueue.offer(2);
        breadQueue.offer(1);
        breadQueue.offer(5);
        breadQueue.offer(2);
        breadQueue.offer(4);

        int breadinstore = 10;
        int servedcount = 0;
        System.out.println("Initial queue: " + breadQueue);
        System.out.println("Bread in store: " + breadinstore);

        while(!breadQueue.isEmpty() && breadinstore >= breadQueue.peek()){
            int needed = breadQueue.poll();
            breadinstore -= needed;
            servedcount++;
        }

        System.out.println("People served: " + servedcount);
        System.out.println("Bread left: " + breadinstore);
        System.out.println("Still waiting: " + breadQueue);

    }
}
