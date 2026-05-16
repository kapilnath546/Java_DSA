public class Queuerunner {
    public static void main(String[] args) {
        Queue nums= new Queue();
        nums.enQueue(5);
        nums.enQueue(22);
        nums.enQueue(2);
        nums.enQueue(228);
        nums.enQueue(18);
        nums.enQueue(38);
        nums.enQueue(8);

        nums.deQueue();

        nums.show();
    }
}
