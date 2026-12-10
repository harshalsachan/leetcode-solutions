class MedianFinder {
    private PriorityQueue<Integer> leftHalf;
    private PriorityQueue<Integer> rightHalf;

    public MedianFinder() {
        leftHalf = new PriorityQueue<>(Collections.reverseOrder());
        rightHalf = new PriorityQueue<>();
    }
    
    public void addNum(int num) {
        leftHalf.offer(num);

        rightHalf.offer(leftHalf.poll());

        if(rightHalf.size() > leftHalf.size()) {
            leftHalf.offer(rightHalf.poll());
        }
    }
    
    public double findMedian() {
       if(leftHalf.size() > rightHalf.size()) return leftHalf.peek();
       return (leftHalf.peek() + rightHalf.peek()) / 2.0;
    }
}

/**
 * Your MedianFinder object will be instantiated and called as such:
 * MedianFinder obj = new MedianFinder();
 * obj.addNum(num);
 * double param_2 = obj.findMedian();
 */
