public class QueueB {

    static class Queue{
        int size;
        int front;
        int rear;
        int arr[];

        Queue(int size){
            this.size = size;
            this.front = -1;
            this.rear = -1;
            this.arr = new int[size];
        }

        boolean isEmpty(){
            return front == rear;
        }

        boolean isFull(){
            return rear == size - 1;
        }

        void enqueue(int data){
            if(isFull()){
                System.out.println("Queue is full");
                return;
            }
            if(front==-1){
                front++;
            }
            rear++;
            arr[rear] = data;
        }

        int dequeue(){
            if(isEmpty()){
                System.out.println("Queue is empty");
                return -1;
            }
            front++;
            return arr[front];
        }

        void display(){
            for(int i=front;i<=rear;i++){
                System.out.print(arr[i]+" -> ");
            }
            System.out.println("null");
        }

        int peek(){
            if(isEmpty()){
                return -1;
            }
            return arr[front];
        }
    }

    public static void main(String[] args) {
        Queue q = new Queue(5);
        q.enqueue(10);
        q.enqueue(20);
        q.enqueue(30);
        q.enqueue(25);
        q.enqueue(14);
        System.out.println(q.peek());
        q.display();
    }

}
