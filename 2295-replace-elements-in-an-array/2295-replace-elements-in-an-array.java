class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        // int n = nums.length;
        // int m = operations.length;

        // for(int j = 0; j < m; j++){
        //     for(int i = 0; i < n; i++){
        //        if(nums[i] == operations[j][0]) {
        //             nums[i] = operations[j][1];
        //             break;
        //         }
        //     }
        // }
        // return nums;
        
        HashMap<Integer, Integer> map = new HashMap<>();

        for(int i = 0; i < nums.length; i++) {
            map.put(nums[i], i);
        }

        for(int i = 0; i < operations.length; i++) {

            int oldValue = operations[i][0];
            int newValue = operations[i][1];

            int index = map.get(oldValue);

            nums[index] = newValue;

            map.remove(oldValue);
            map.put(newValue, index);
        }
        return nums;
    }
}