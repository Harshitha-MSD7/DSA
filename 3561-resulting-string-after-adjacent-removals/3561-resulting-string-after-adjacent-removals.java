class Solution {
    /*
    -> remove the leftmost pair that has (absolute ascii value difference == 1 (edge case : a-z applies))
    -> hten shit the remaining chars to the left 
    */
    public String resultingString(String s) {
        int n = s.length();
        StringBuilder sb = new StringBuilder();

        for(int i = 0; i<n; i++){

            char c = s.charAt(i);
            int len = sb.length();
            // Delete
            if (len > 0 && isConsecutive(sb.charAt(len - 1), c)) {
                sb.deleteCharAt(len - 1);
            } else {
                sb.append(c);
            }
        }

        return sb.toString();
    }

    private boolean isConsecutive(char a, char b) {
        int diff = Math.abs(a - b);
        return diff == 1 || diff == 25;
    }
}