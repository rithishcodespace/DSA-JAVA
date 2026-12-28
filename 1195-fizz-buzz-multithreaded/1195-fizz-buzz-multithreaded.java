// Divisible by both 3 and 5 -> """fizzbuzz"""
// Divisible by 3 only -> """fizz"""
// Divisible by 5 only -> """buzz"""
// Not divisible by 3 or 5 -> The number itself

class FizzBuzz {
    private int n, state;

    public FizzBuzz(int n) {
        this.n = n;
        state = 1;
    }

    // printFizz.run() outputs "fizz".
    public synchronized void fizz(Runnable printFizz) throws InterruptedException {
        while(state <= n){
            while(state <= n && (state % 3 != 0 || state % 5 == 0)){
                wait(); // t1 waits
            }

            if(state > n) {
                notifyAll();
                return;
            }

            printFizz.run();

            state = state+1;

            notifyAll();   
        }
    }

    // printBuzz.run() outputs "buzz".
    public synchronized void buzz(Runnable printBuzz) throws InterruptedException {
        while(state <= n){
            while(state <= n && (state % 5 != 0 || state % 3 == 0)){
                wait(); // t2 waits
            }

            if(state > n) {
                notifyAll();
                return;
            }

            printBuzz.run();

            state = state+1;   

            notifyAll();     
        }
    }

    // printFizzBuzz.run() outputs "fizzbuzz".
    public synchronized void fizzbuzz(Runnable printFizzBuzz) throws InterruptedException {
        while(state <= n){
            while(state <= n && (state % 3 != 0 || state % 5 != 0)){
                wait(); // t3 waits
            }

            if(state > n) {
                notifyAll();
                return;
            }

            printFizzBuzz.run();

            state = state+1;    

            notifyAll();     
        }
    }

    // printNumber.accept(x) outputs "x", where x is an integer.
    public synchronized void number(IntConsumer printNumber) throws InterruptedException {
        while(state <= n){
            while(state <= n && (state % 3 == 0 || state % 5 == 0)){
                wait(); // t1 waits
            }

            if(state > n) {
                notifyAll();
                return;
            }

            printNumber.accept(state);

            state = state+1;  

            notifyAll();       
        }
    }
}