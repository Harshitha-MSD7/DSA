class Solution {
    public int findLucky(int[] arr) {
        int largest = Integer.MIN_VALUE;
        HashMap<Integer, Integer> map = new HashMap<>();

        for(int num : arr){
            if(! map.containsKey(num)){
                map.put(num, 0);
            }
            map.put(num, map.get(num) + 1);
        }

        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            int lol = entry.getKey();
            if(lol == entry.getValue()){
                largest = Math.max(largest, lol);
            }
        }


        if(largest == Integer.MIN_VALUE){
            return -1;
        }
        return largest;
    }
}