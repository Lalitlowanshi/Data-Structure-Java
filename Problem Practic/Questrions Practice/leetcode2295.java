

class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {

        HashMap<Integer, Integer> map = new HashMap<>();

        // Store element and its index
        for (int i = 0; i < nums.length; i++) {
            map.put(nums[i], i);
        }

        // Perform operations
        for (int[] op : operations) {

            int oldValue = op[0];
            int newValue = op[1];

            int index = map.get(oldValue);

            nums[index] = newValue;

            map.remove(oldValue);
            map.put(newValue, index);
        }

        return nums;
    }
}




// Time Limit Exceeded (TLE)...

// class Solution {
//     public int[] arrayChange(int[] nums, int[][] op) {
//         int n = nums.length;
//         int m = op.length;

//         for(int i=0; i<m; i++){
//             for(int j=0; j<n; j++){
//                 if(nums[j] == op[i][0]){
//                     nums[j] = op[i][1];
//                 }
//             }
//         }
//         return nums;
//     }
// }
