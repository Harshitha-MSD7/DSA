class MyCalendar {

    TreeMap<Integer, Integer> busy;

    public MyCalendar() {
        busy = new TreeMap<>(); 
    }
    
    public boolean book(int startTime, int endTime) {
        Integer prevStart = busy.floorKey(startTime);
        Integer prevEnd = Integer.MIN_VALUE;
        if(prevStart != null) prevEnd = busy.get(prevStart);
        Integer nextStart = busy.ceilingKey(startTime);
        if((prevEnd == null || prevEnd <= startTime) && (nextStart == null || endTime <=  nextStart)){
            busy.put(startTime, endTime);
            return true;
        }

        return false;
    }
}

/**
 * Your MyCalendar object will be instantiated and called as such:
 * MyCalendar obj = new MyCalendar();
 * boolean param_1 = obj.book(startTime,endTime);
 */