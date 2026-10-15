class Solution {
    public int maxArea(int[] heights) {
        int n = heights.length;

        int start =0;
        int res = 0;
        int end = n-1;

        while(start<end)
        {
            int area = (end - start) * Math.min(heights[start],heights[end]);

            res = Math.max(res, area);

            if(heights[start]<heights[end])
            {
                start++;
            }
            else{
                end--;
            }            
        }
        return res;
        
    }
}
