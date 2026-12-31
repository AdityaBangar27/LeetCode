class Solution {
    public int[] intersect(int[] nums1, int[] nums2) {
        //using Hash Table

        // HashMap<Integer,Integer> map = new HashMap<>();

        // for(int num : nums1){
        //     if(map.containsKey(num)){
        //         map.put(num,map.get(num)+1);
        //     }else{
        //         map.put(num,1);
        //     }
        // }

        // int ans[] = new int[Math.min(nums1.length,nums2.length)];
        // int i = 0;
        // for(int num : nums2){
        //     if(map.containsKey(num) && map.get(num) > 0){
        //         ans[i++] = num;
        //         map.put(num, map.get(num) - 1);
        //     }
        // }

        // return Arrays.copyOf(ans, i);



        //Using Two pointer and sorting

        Arrays.sort(nums1);
        Arrays.sort(nums2);

        int i = 0;
        int j = 0;
        int k = 0;
        
        ArrayList<Integer> list = new ArrayList<>();

        while(i < nums1.length && j < nums2.length){
            if(nums1[i] == nums2[j]){
                list.add(nums1[i]);
                i++;
                j++;
            }else if(nums1[i] > nums2[j]){
                j++;
            }else{
                i++;
            }
        }

        int n = list.size();
        int arr[] = new int[n];
        for(int z = 0; z < n; z++){
            arr[z] = list.get(z);
        }
        return arr;
    }
}