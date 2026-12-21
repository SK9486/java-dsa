    class MedianFinder {
        PriorityQueue<Integer> max;
        PriorityQueue<Integer> min;
        public MedianFinder() {
            min = new PriorityQueue<>();
            max = new PriorityQueue<>((a,b)->Integer.compare(b,a));
        }
        
        public void addNum(int num) {
            if(max.isEmpty()){
                max.offer(num);
            }else{
                if(num <= max.peek()){
                    max.offer(num);
                }else{
                    min.offer(num);
                }
            }
            // balancing
            while(max.size() > min.size() + 1){
                min.offer(max.poll());
            }
            while(min.size() > max.size()){
                max.offer(min.poll());
            }
        }
        
        public double findMedian() {
            if(max.size() == min.size()){
                return (max.peek() + min.peek()) / 2.0;
            }else{
                return (double) (max.peek());
            }
        }
    }

    /**
    * Your MedianFinder object will be instantiated and called as such:
    * MedianFinder obj = new MedianFinder();
    * obj.addNum(num);
    * double param_2 = obj.findMedian();
    */