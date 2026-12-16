class Solution {
    public long maxProduct(int[] nums) {
        long first = 0, second = 0;
        for(int num: nums){
            long abs = Math.abs(num);
            if(abs > first){
                second = first;
                first = abs;
            }else if(abs > second){
                second = abs;
            }
        }
        return first*second*100000;
    }
}