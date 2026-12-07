class Solution {
    /*
    -> Loop the chars in the string one by one
    -> Remember Front and back edge case
    -> place food always at the left if possible
    -> Increment food variable after placing a food and
    -> after placing food change the char from '.' to 'F'
    -> return food
    */
    
    public int minimumBuckets(String hamsters) {
        int food = 0;
        char[] arr = hamsters.toCharArray();

        for(int i = 0; i<hamsters.length(); i++){
            // Found Hamster -> Need to feed
            if(arr[i] == 'H') {
                // can place food at left
                if ((i - 1) >= 0 && arr[i - 1] == 'F') {
                    continue;
                }
                boolean placed = false;
                if((i+1) < hamsters.length()  && arr[i+1] == '.'){
                    arr[i+1] = 'F';
                    food++;
                    placed = true;
                }
                else if((i-1) >= 0  && arr[i-1] == '.'){
                    arr[i-1] = 'F';
                    food++;
                    placed = true;
                    continue;
                }
                // Check if we fed
                if(!placed) return -1;
            }

            // if we saw a 'F' or '.' do nothing

        }

        return food;
    }
}