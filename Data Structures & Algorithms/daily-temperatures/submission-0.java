class Solution {
    public int[] dailyTemperatures(int[] temp) {
        Stack<Integer> s = new Stack<>();
        int res[] = new int[temp.length];

        for(int idx=temp.length-1;idx>= 0; idx--){
            while (!s.isEmpty() && temp[idx] >= temp[s.peek()]) {
                s.pop();
            }
            if(s.isEmpty()){
                res[idx]=0;
            }else{
                res[idx]=s.peek()-idx;
            }
            s.push(idx);
        }
        return res;
    }
}
