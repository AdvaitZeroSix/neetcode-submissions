class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int l,r;
        l=0;
        r=numbers.length-1;
        int sum=numbers[l]+numbers[r];
        while(sum!=target){
            if(sum<target){
                l++;
            }
            else{
                r--;
            }
            sum=numbers[l]+numbers[r];
        }
        int[] arr={l+1,r+1};
        return arr;
    }
}
