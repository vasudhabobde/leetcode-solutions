class Solution {
    public boolean isPalindrome(int x) {
        int revN = 0;
        int dup = x;
        if(x<0){
            return false ;
        }
        while(x>0){
            int lastdigit = x%10;
            x=x/10;
            revN=(revN*10)+lastdigit;    
        }
    
        return dup==revN;
    }

}