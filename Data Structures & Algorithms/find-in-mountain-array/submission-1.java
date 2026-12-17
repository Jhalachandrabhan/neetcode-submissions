/**
 * // This is MountainArray's API interface.
 * // You should not implement it, or speculate about its implementation
 * interface MountainArray {
 *     public int get(int index) {}
 *     public int length() {}
 * }
 */
 
class Solution {
    public int findInMountainArray(int target, MountainArray mountainArr) {


     if(mountainArr.length()<3)
     {
        return -1;
     }


        int peak = findPeak(mountainArr);
       int firstTry = pl(mountainArr, 0 , peak, target);
        if(firstTry == -1)
        {
            return pl(mountainArr, peak+1, mountainArr.length()-1, target);
        }
        return firstTry;
    }
    int findPeak(MountainArray nums)
    {
        int start = 0;
        int end = nums.length()-1;

        while(start<end)
        {
            int mid = start + (end - start)/2;

            if(nums.get(mid)<nums.get(mid+1))
            {
                start = mid+1;
            }
            else{
            end = mid;
            }
        }
        return start;
    }
    int pl(MountainArray nums, int start , int end, int target)
    {
        boolean isAsc = nums.get(start) < nums.get(end);
        while(start <= end){
            int mid = start + (end - start) / 2;

            if(nums.get(mid) == target) return mid;

            if(isAsc){
                if(nums.get(mid) < target) start = mid + 1;
                else end = mid - 1;
            }else{
                if(nums.get(mid) > target) start = mid + 1;
                else end = mid - 1;
            }
        }
        return -1;
    }
}