class Solution {
    public int minLights(int[] lights) {
        
        int n = lights.length;
        int[] prefix = new int[n];

        // Building prefix array
        for(int i = 0; i < n; i++){
            if(lights[i] == 0) continue;
            int lowerBound = Math.max(0,i-lights[i]);
            int upperBound = Math.min(n-1, i+lights[i]);
            prefix[lowerBound]++;
            if(upperBound+1 < n){
                prefix[upperBound+1]--;
            }
        }

        for(int i = 1; i< n; i++){
            prefix[i] += prefix[i-1];
        }

        int bulbs = 0;

        for(int i = 0; i < n; i++){
            if(prefix[i] == 0){
                bulbs++;
                // fixed window of size 3
                for(int j = 0; j < 3; j++){
                    if(i+j < n){
                        prefix[i+j]++;
                    }
                }
            }
        }

        return bulbs;

    }
}