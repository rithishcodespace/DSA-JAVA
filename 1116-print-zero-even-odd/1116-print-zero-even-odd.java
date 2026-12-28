// we use while loop, since after notifying all threads, the thread need to recheck whether is it allowed using state variable

class ZeroEvenOdd {
    private int n, state;
    
    public ZeroEvenOdd(int n) {
        this.n = n;
        this.state = 0;
    }

    // printNumber.accept(x) outputs "x", where x is an integer.
    public synchronized void zero(IntConsumer printNumber) throws InterruptedException {
        for(int i=1;i<=n;i++){
            while(state != 0){
                wait(); // t1 goes to wait state 
            }

            printNumber.accept(0); // print 0

            if(i%2 != 0){
                state = 1; // odd
            }
            else{
                state = 2; // even
            }

            notifyAll();
        }
    }

    public synchronized void even(IntConsumer printNumber) throws InterruptedException {
        for(int i=2;i<=n;i+=2){
            while(state != 2){
                wait(); // t2 goes to wait state
            } 

            printNumber.accept(i);
            
            state = 0;

            notifyAll();
        }
    }

    public synchronized void odd(IntConsumer printNumber) throws InterruptedException {
        for(int i=1;i<=n;i+=2){
            while(state != 1){
                wait(); // t2 goes to wait state
            } 

            printNumber.accept(i);
            
            state = 0;

            notifyAll();
        }
    }
}