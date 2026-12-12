class Solution {
    public long maxProduct(int[] nums) {
        int n = nums.length;
        long a =0; // the largest and second largest
        long b = 0;

        for(int x : nums){
            x = Math.abs(x);
            if(x>a){
                b = a;
                a = x;
            }
            else if(x>b){
                b = x;
            }
        }

        return a*b*100000;

        
    }
}