package Practice;

import java.util.Collections;
import java.util.PriorityQueue;

/**
 * LeetCode 295: Find Median from Data Stream
 * Difficulty: Hard
 * 
 * The median is the middle value in an ordered integer list. If the size of the list 
 * is even, there is no middle value, and the median is the mean of the two middle values.
 * 
 * Implement the MedianFinder class:
 * - MedianFinder() initializes the MedianFinder object.
 * - void addNum(int num) adds the integer num from the data stream to the data structure.
 * - double findMedian() returns the median of all elements so far.
 * 
 * Approach:
 * - Dual Heap (Max-Heap + Min-Heap) to partition the stream into two balanced halves.
 * - smallHalf (Max-Heap): stores the smaller half of elements; root is the largest of the small half.
 * - largeHalf (Min-Heap): stores the larger half of elements; root is the smallest of the large half.
 * - Invariants maintained after every addNum():
 *   1. Every element in smallHalf <= every element in largeHalf.
 *   2. smallHalf.size() == largeHalf.size() or smallHalf.size() == largeHalf.size() + 1.
 * - When adding num:
 *   1. Push num into smallHalf, then move its maximum into largeHalf to preserve ordering.
 *   2. If largeHalf grows larger than smallHalf, move its minimum back to smallHalf.
 * 
 * Complexity:
 * - Time:
 *   - addNum(): O(log n) for heap insertions and removals.
 *   - findMedian(): O(1) direct peek at heap roots.
 * - Space: O(n) to store all n elements across the two heaps.
 */
public class FindMedianFromDataStream {

    private final PriorityQueue<Integer> smallHalf;
    private final PriorityQueue<Integer> largeHalf;

    public FindMedianFromDataStream() {
        this.smallHalf = new PriorityQueue<>(Collections.reverseOrder());
        this.largeHalf = new PriorityQueue<>();
    }

    public void addNum(int num) {
        // Insert into max-heap, then push its top into min-heap so ordering invariant holds
        smallHalf.offer(num);
        largeHalf.offer(smallHalf.poll());

        // Rebalance so smallHalf has either equal size or 1 more element than largeHalf
        if (largeHalf.size() > smallHalf.size()) {
            smallHalf.offer(largeHalf.poll());
        }
    }

    public double findMedian() {
        if (smallHalf.isEmpty()) {
            return 0.0;
        }
        if (smallHalf.size() > largeHalf.size()) {
            return smallHalf.peek();
        }
        return ((double) smallHalf.peek() + largeHalf.peek()) / 2.0;
    }

    public static void main(String[] args) {
        // Test 1: Standard LeetCode example [1, 2, 3]
        FindMedianFromDataStream finder1 = new FindMedianFromDataStream();
        finder1.addNum(1);
        finder1.addNum(2);
        System.out.println("Test 1a (after [1, 2]): " + finder1.findMedian()); // Expected: 1.5
        finder1.addNum(3);
        System.out.println("Test 1b (after [1, 2, 3]): " + finder1.findMedian()); // Expected: 2.0

        // Test 2: Negative numbers and descending insertion [-1, -2, -3, -4, -5]
        FindMedianFromDataStream finder2 = new FindMedianFromDataStream();
        int[] stream2 = {-1, -2, -3, -4, -5};
        for (int num : stream2) {
            finder2.addNum(num);
        }
        System.out.println("Test 2 ([-1..-5]): " + finder2.findMedian()); // Expected: -3.0

        // Test 3: Duplicate values [5, 5, 5, 5]
        FindMedianFromDataStream finder3 = new FindMedianFromDataStream();
        int[] stream3 = {5, 5, 5, 5};
        for (int num : stream3) {
            finder3.addNum(num);
        }
        System.out.println("Test 3 ([5, 5, 5, 5]): " + finder3.findMedian()); // Expected: 5.0

        // Test 4: Unsorted mixed stream [6, 10, 2, 6, 5, 0] -> sorted [0, 2, 5, 6, 6, 10]
        FindMedianFromDataStream finder4 = new FindMedianFromDataStream();
        int[] stream4 = {6, 10, 2, 6, 5, 0};
        for (int num : stream4) {
            finder4.addNum(num);
        }
        System.out.println("Test 4 ([6, 10, 2, 6, 5, 0]): " + finder4.findMedian()); // Expected: 5.5
    }
}
