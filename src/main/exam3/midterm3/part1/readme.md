## Part 1

Complete  the SearchThread.java file using threads and concurrency.

In the main function, you have an static List of numbers called numbers initialized with a set of values and randomized.

Requirements:

1. Write code to create TWO threads to search for the target number provided in the code. You may turn SearchThread into a Thread or Runnable if you like, for this purpose.
2. Every thread stores a start index (integer) and ending index (integer).
3. In main, create the threads with *NON-OVERLAPPING* segments of the array.  I.e., every thread would search half the array only.
4. A thread that finds the target should set the found index and a boolean FLAG to true. These have been declared for you.
5. All threads should not continue searching if the target is found.
6. In main(), write code to wait on all threads to finish then output the found index and the amount of time it took.  Hint: Use System.nanoTime() to get the time.
