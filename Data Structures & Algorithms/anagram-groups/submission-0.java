class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String,List<String>> hm= new HashMap<>();
        for (String s:strs){
            char[] charArray=s.toCharArray();//convert string to char array
            Arrays.sort(charArray);//sorting the array
            String sorteds= new String(charArray);//again convert into string
            // hm.putIfAbsent(sorteds,new ArrayList<>()); eiter this or below one
            if(!hm.containsKey(sorteds)){
                hm.put(sorteds,new ArrayList<>());
            }
            hm.get(sorteds).add(s);
        }
            
        return new ArrayList<>(hm.values());
    }
}