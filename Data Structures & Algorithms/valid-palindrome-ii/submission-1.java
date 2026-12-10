class Solution {
    public boolean validPalindrome(String s) {
        int start = 0;
        int end = s.length()-1;

        while(start<end)
        {
            if(s.charAt(start) != s.charAt(end))
            {
                return isPal(s,start+1,end) || isPal(s,start,end-1);
            }
            start++;
            end--;
        }
        return true;
    }

    public static boolean isPal(String s,int start,int end)
    {
        while(start<end)
        {
            if(s.charAt(start)!=s.charAt(end))
            {
                return false;
            }
            start++;
            end--;
        }
        return true;
    }
}