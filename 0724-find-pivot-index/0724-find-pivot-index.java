class Solution {
    public int pivotIndex(int[] nums) {
       
        int n = nums.length;
        //int prefix = 0;
        //int suffix = 0;
        if(nums.length == 0) return -1;
        if(nums.length == 1) return 0;

            int[] suffix = new int[n];
            suffix[n-1] = nums[n-1];
            int[] prefix = new int[n];
            prefix[0] = nums[0];

        // populate the prefix an
        for(int i = 0; i<n-1; i++){		
            prefix[i+1] = prefix[i] + nums[i+1];
        }
        for(int i = n-1; i>0; i--){		
            suffix[i-1] = suffix[i] + nums[i-1];
        }
            
        for(int j = 0; j<n; j++){
        	if(prefix[j] == suffix[j]) return j;
        }

        return -1;

    }
}
/*
// [1, 2, 3, 4, 3, 2, 1]
// [1, 3, 6, 10, 13, 15, 16]
// [16, 15, 13, 10, 6, 3, 1]
// [1, 2]

// [1, 2, 7, 100000, 2, 2, 2, 2, 2]
// PREFIX: [1, 3, 10, 100,010 // -100,010, 100,012, ..., 100,020 // -2]
public int equi(int[] nums){
	int n = nums.length;
//int prefix = 0;
//int suffix = 0;
if(nums.length == 0) return -1;
if(nums.length == 1) return 0;

	int[] suffix = new int[n];
	suffix[n-1] = nums[n-1];
	int[] prefix = new int[n];
	prefix[0] = nums[0];

	// populate the prefix an
	for(int i = 0; i<n-1; i++){		prefix[i+1] = prefix[i] + nums[i+1];
	}
for(int i = n-1; i>0; i--){		suffix[i-1] = suffix[i] + nums[i-1];
	}
	
for(int j = 0; j<n; j++){	if(prefix[j] == suffix[j]) return j;
}

return -1;
// 


*/