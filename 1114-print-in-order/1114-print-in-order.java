// while -> rechecks if i have correct state value, after notifyAll

class Foo {

    private int state;

    public Foo() {
        state = 0; 
    }

    public synchronized void first(Runnable printFirst) throws InterruptedException {
        while(state != 0){
            wait(); // t1 goes to wait state
        }

        printFirst.run(); // printFirst.run() outputs "first". Do not change or remove this line.

        state = 1;

        notifyAll();

    }

    public synchronized void second(Runnable printSecond) throws InterruptedException {
        while(state != 1){
            wait(); // t2 goes to wait state
        }

        printSecond.run();

        state = 2;

        notifyAll();
    }

    public synchronized void third(Runnable printThird) throws InterruptedException {
        while(state != 2){
            wait(); // t3 goes to wait state
        }

        printThird.run();

        state = 0;

        notifyAll();
    }
}