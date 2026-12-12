class Solution {
    public int compress(char[] chars) {
        int w = 0; // write pointer
        int r = 0; // read pointer

        while (r < chars.length) {
            char currentChar = chars[r];
            int count = 0;

            // Count all consecutive occurrences of currentChar
            while (r < chars.length && chars[r] == currentChar) {
                r++;
                count++;
            }

            // Write the character
            chars[w++] = currentChar;

            // Write the count digits only if count > 1
            if (count > 1) {
                for (char digit : String.valueOf(count).toCharArray()) {
                    chars[w++] = digit;
                }
            }
        }

        return w;
    }
}