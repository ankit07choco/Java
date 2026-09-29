import java.util.*;
class Solution{
    public List<List<String>> groupAnagrams(String[] strs){
        if(strs == null || strs.length==0){
            return new ArrayList<>();
        }

        Map<String,List<String>> map=new HashMap<>();

        for(String str:strs){
            if(str == null){
                continue;
            }
            char[] charArray=str.toCharArray();
            Arrays.sort(charArray);
            String sortedStr=String.valueOf(charArray);

            if(!map.containsKey(sortedStr)){
                map.put(sortedStr,new ArrayList<>());
            }
            map.get(sortedStr).add(str);
        }

        return new ArrayList<>(map.values());
    }
    public static void main(String[] args) {
        Solution sol = new Solution();
        String[] strs = {"eat", "tea", "tan", "ate", "nat", "bat"};
        System.out.println(sol.groupAnagrams(strs));
    }
}