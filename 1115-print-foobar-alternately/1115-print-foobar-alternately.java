class FooBar {
    private int n, state;

    public FooBar(int n) {
        this.n = n;
        this.state = 0;
    }

    public synchronized void foo(Runnable printFoo) throws InterruptedException {
        
        for (int i = 0; i < n; i++) {
            
        	while(state != 0){
                wait(); // t1 waits
            }

        	printFoo.run(); // printFoo.run() outputs "foo". Do not change or remove this line.

            state = 1;

            notifyAll(); // releases the lock and wakes up the threads waiting for (this) lock
        }
    }

    public synchronized void bar(Runnable printBar) throws InterruptedException {
        
        for (int i = 0; i < n; i++) {
            
            while(state != 1){
                wait();
            }

        	printBar.run(); // printBar.run() outputs "bar". Do not change or remove this line.

            state = 0;

            notifyAll(); // releases the lock and wakes up the threads waiting for (this) lock
        }
    }
}