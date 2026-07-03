class Solution {
    public boolean isPalindrome(String s) {
        // s = s.replace(" ","");//this line is just for remove the all spaces. It is not required when we write nxt line
        
        s = s.replaceAll("[^a-zA-Z0-9]","");
        s = s.toLowerCase();
        int left = 0;
        int right = s.length()-1;
        for (char c : s.toCharArray()){
            if(s.charAt(left) != s.charAt(right)){
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
}
