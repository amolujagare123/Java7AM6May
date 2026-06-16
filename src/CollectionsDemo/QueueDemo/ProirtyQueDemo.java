package CollectionsDemo.QueueDemo;

import java.util.PriorityQueue;

public class ProirtyQueDemo {

    public static void main(String[] args) {

        PriorityQueue<Integer> pq = new PriorityQueue<>();

        pq.offer(12);
        pq.offer(22);
        pq.offer(13);
        pq.offer(42);
        pq.offer(15);
        pq.offer(62); // 12 13 15 22 42 62

        System.out.println(pq);
        System.out.println(pq.poll());
        System.out.println(pq.poll());
        System.out.println(pq.poll());
        System.out.println(pq.poll());
        System.out.println(pq.poll());
        System.out.println(pq.poll());

    }
}
