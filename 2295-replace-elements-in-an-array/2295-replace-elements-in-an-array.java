class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {

        Map<Integer,Integer> map = new LinkedHashMap<>();
        int n = nums.length;
        int m = operations.length;

        for(int i=0;i<n;i++){
            map.put(nums[i],i);
        }

        for(int i=0;i<m ;i++){
            int toBeReplaced = operations[i][0];
            int replacedBy = operations[i][1];

            if(map.containsKey(toBeReplaced)){
                int idx = map.remove(toBeReplaced);
                map.put(replacedBy,idx);
            }
        }

      
       for(int key : map.keySet()){
        nums[map.get(key)] = key;
        
       }

       return nums;

        

        
        
    }
}