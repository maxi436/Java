public class main {
    public void main() {
        Object[] a = {0,1,2,3,4};
        Queue queue = new Queue();
        queue.enqueue(5);
        queue.enqueue(a);

        while (!queue.isEmpty()) {
            System.out.println(queue.dequeue());
        }
    }
}
