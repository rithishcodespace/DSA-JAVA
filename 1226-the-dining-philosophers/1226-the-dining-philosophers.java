// instead of lock every left spoon, and then trying to lock the right one
// each philospher should take lower value first and then pick the greater one
// p1 -> 0,1
// p2 -> 1,2
// p3 -> 2,3
// p4 -> 3,4
// p5 -> 4,0

class DiningPhilosophers {

    Semaphore[] forks;

    public DiningPhilosophers() {
        forks = new Semaphore[5];

        for(int i=0;i<5;i++){
            forks[i] = new Semaphore(1); // 1 permit
        }
    }

    // call the run() method of any runnable to execute its code
    public void wantsToEat(int philosopher, Runnable pickLeftFork, Runnable pickRightFork, Runnable eat, Runnable putLeftFork, Runnable putRightFork) throws InterruptedException {
        int left = philosopher;
        int right = (philosopher + 1)%5;

        int first = Math.min(left, right);
        int second = Math.max(left, right);

        forks[first].acquire(); // pick first fork
        try{
            forks[second].acquire(); // pick second fork
            try{
                pickLeftFork.run();
                pickRightFork.run();

                eat.run();

                putLeftFork.run();
                putRightFork.run();
            }
            finally{
                forks[second].release(); // put second lock
            }
        }
        finally{
            forks[first].release(); // put first lock
        }
    }
}