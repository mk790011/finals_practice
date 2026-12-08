package midterm3.part1;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.random.RandomGenerator;

public class SearchThread extends Thread{

    // IN YOUR FINAL SOLUTION DO NOT MODIFY ANYTHING FROM HERE
    private static long TARGET_VALUE = 0xC0DE; //the value all threads are searching for

    private final static int sizeOfArray = 1000000;
    private final static List<Integer> numbers = new ArrayList<>(sizeOfArray);

    static {
        for (int i = 0; i < sizeOfArray; i++) {
            numbers.add(i);
        }
        Collections.shuffle(numbers, RandomGenerator.getDefault());
    }
    // IN YOUR FINAL SOLUTION DO NOT MODIFY ANYTHING TO HERE

    private final int startIndex;
    private final int endIndex;
    private static int foundIndex = -1;
    private static boolean foundFLAG = false;

    public SearchThread(int startIndex, int endIndex){
        this.startIndex = startIndex; 
        this.endIndex = endIndex; 
    }

    @Override 
    public void run(){
        for(int i = startIndex; !foundFLAG && i < endIndex; i++){
            if(numbers.get(i).longValue() == (TARGET_VALUE)){
                foundFLAG = true; 
                foundIndex = i; 
                break; 
            }
        }
    }

    public static void main(String[] args) throws InterruptedException {
        long diff;
        long start = System.nanoTime(); //start counter

        //============Your code goes here=================
        int mid = sizeOfArray/2; 
        // Runnable run1 = new SearchThread(0, mid); 
        // Thread thread1 = new Thread(run1); 
        // run1 = new SearchThread(mid, sizeOfArray); 
        // Thread thread2 = new Thread(run1); 

        SearchThread search = new SearchThread(0, mid); 
        SearchThread search2 = new SearchThread(mid, sizeOfArray); 
        
        search.start(); 
        search2.start(); 
        search.join(); 
        search2.join(); 
        
        diff = (System.nanoTime()-start)/1000;
        System.out.println("Duration: " + diff);
        System.out.println("Target found index: "+ foundIndex);
    }
}
