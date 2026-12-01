class MyCircularDeque {
    int arr[];
    int front;
    int rear;
    int size;
    int count;
    public MyCircularDeque(int k) {
        arr = new int[k];
        size = k;
        front = 0;
        rear = -1;
        count = 0;
    }
    
    public boolean insertFront(int value) {
        if(count == size)
            return false;
            if (count == 0){
                front = 0;
                rear = 0;
            }
         else {
            front = (front - 1 + size) % size;
        }
        arr[front] = value;
        count++;

        return true;
    }
    
    public boolean insertLast(int value) {
        if(count == size)
            return false;

        rear = (rear + 1) % size;
        arr[rear] = value;
        count++;

        return true;
    }
    
    public boolean deleteFront() {
        if(count == 0)
            return false;

        front = (front + 1) % size;
        count--;

        if(count == 0) {
            front = 0;
            rear = -1;
        }

        return true;
    }
    
    
    public boolean deleteLast() {
        if(count == 0)
            return false;

        rear = (rear - 1 + size) % size;
        count--;

        if(count == 0) {
            front = 0;
            rear = -1;
        }

        return true;
    }
    
    public int getFront() {
         if(count == 0)
            return -1;

        return arr[front];
    }
    
    public int getRear() {
        if(count == 0)
            return -1;

        return arr[rear];
    }
    
    public boolean isEmpty() {
       return count == 0; 
    }
    
    public boolean isFull() {
        return count == size; 
    }
}

/**
 * Your MyCircularDeque object will be instantiated and called as such:
 * MyCircularDeque obj = new MyCircularDeque(k);
 * boolean param_1 = obj.insertFront(value);
 * boolean param_2 = obj.insertLast(value);
 * boolean param_3 = obj.deleteFront();
 * boolean param_4 = obj.deleteLast();
 * int param_5 = obj.getFront();
 * int param_6 = obj.getRear();
 * boolean param_7 = obj.isEmpty();
 * boolean param_8 = obj.isFull();
 */