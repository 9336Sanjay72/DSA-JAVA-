class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        int n=nums.length;
        Map<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<n;i++){
            map.put(nums[i],i);
        }
        for(int[]arr:operations){
            int first=arr[0];
            int second=arr[1];
            int index=map.get(first);
            nums[index]=second;
            map.put(second,index);
        }
        return nums;
    }
}