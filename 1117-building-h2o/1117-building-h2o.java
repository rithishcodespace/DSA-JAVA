// The barrier makes threads wait until all 3 threads call barrier.await().
// Once all 3 threads reach the barrier, they are released and can continue execution.

// count tracks how many threads have reached the barrier in the current group.
// generation identifies the current group.

class H2O {

    int count=0, generation=0;
    Semaphore hydrogen, oxygen; // counting semaphore

    public H2O() {
        hydrogen = new Semaphore(2); // 2 permit
        oxygen = new Semaphore(1); // 1 permitt
    }

    public void hydrogen(Runnable releaseHydrogen) throws InterruptedException {
        hydrogen.acquire();
        releaseHydrogen.run();  // releaseHydrogen.run() outputs "H". Do not change or remove this line.

        barrier();
        hydrogen.release(); // this line can be executed only after barrier allows
    }

    public void oxygen(Runnable releaseOxygen) throws InterruptedException {
        oxygen.acquire();
		releaseOxygen.run(); // releaseOxygen.run() outputs "O". Do not change or remove this line.

        barrier();
        oxygen.release(); // this line can be executed only after barrier allows
    }

    public synchronized void barrier() throws InterruptedException{
        count++;
        int currentGeneration = generation;

        if(count == 3){
            count=0;
            generation++; // next group
            notifyAll(); // make all waiting threads to print (H H O) one by one by acquiring (this) lock
        }
        else{
            while(generation == currentGeneration){
                wait(); // makes the current thread to wait
            }
        }
    }
}