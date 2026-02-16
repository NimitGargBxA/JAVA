package MultiThreading;
import java.util.*;
import java.util.concurrent.locks.ReentrantLock;

class NumberGenerator {
    private final List<Integer> allNumbers = new ArrayList<>();
    private final int count;
    private final Boolean[] used = new Boolean[300];
    private final ReentrantLock lock = new ReentrantLock();
    NumberGenerator(int count){
        this.count = count;
        Arrays.fill(used, false);
    }

    void incrementAndGet(){
        Random r = new Random();
        while(allNumbers.size() < count){
            int num = r.nextInt(300);
            synchronized (this) {
                if (!used[num]) {
                    allNumbers.add(num);
                    used[num] = true;
                }
            }
        }
    }

    void incrementAndGetLock(){
        Random r = new Random();
        while(allNumbers.size() < count){
            int num = r.nextInt(300);
            lock.lock();
            try {
                if (!allNumbers.contains(num)) {
                    allNumbers.add(num);
                }
            } finally {
                lock.unlock();
            }
        }
    }

    public List<Integer> getAllNumbers() {
        return allNumbers;
    }
}

public class StickerQuestion {
    public static void main() throws InterruptedException {
        NumberGenerator n = new NumberGenerator(100);

//        Thread t1 = new Thread(n::incrementAndGet);
//        Thread t2 = new Thread(n::incrementAndGet);
//        Thread t3 = new Thread(n::incrementAndGet);
//
//        t1.start();
//        t2.start();
//        t3.start();
//
//        t1.join();
//        t2.join();
//        t3.join();

//        HashMap<Integer, Integer> mpp = new HashMap<>();
//        for(Integer i : n.getAllNumbers()){
//            mpp.put(i, mpp.getOrDefault(i, 0) + 1);
//        }
//
//        for(Map.Entry<Integer, Integer> entry : mpp.entrySet()){
//            if(entry.getValue() > 1) System.out.println(entry.getKey());
//        }

        Thread t4 = new Thread(n::incrementAndGetLock);
        Thread t5 = new Thread(n::incrementAndGetLock);
        Thread t6 = new Thread(n::incrementAndGetLock);

        t4.start();
        t5.start();
        t6.start();

        t4.join();
        t5.join();
        t6.join();

        HashMap<Integer, Integer> mpp = new HashMap<>();
        for(Integer i : n.getAllNumbers()){
            mpp.put(i, mpp.getOrDefault(i, 0) + 1);
        }

        for(Map.Entry<Integer, Integer> entry : mpp.entrySet()){
            if(entry.getValue() > 1) System.out.println(entry.getKey());
        }
    }
}
