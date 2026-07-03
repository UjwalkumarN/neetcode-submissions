class Solution {
    public boolean isPalindrome(String s) {
        String cleaned = s.replaceAll("[^A-Za-z0-9]", "").toLowerCase();
        int lp = 0;
        int rp = cleaned.length()-1;

        while(lp<=rp){
            if(cleaned.charAt(lp)==cleaned.charAt(rp)){
                lp++;
                rp--;
            }else{
                return false;
            }
        }
        return true;
    }
}
