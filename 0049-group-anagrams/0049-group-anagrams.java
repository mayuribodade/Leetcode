class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        if(strs.length == 0){
           return  new ArrayList<>();
        }
        if(strs.length == 1){
           return List.of(List.of(strs[0]));
        }
        HashMap<String,List<String>> map = new HashMap<>();
        
        for(String str : strs){
            char[] ch  = str.toCharArray();
            Arrays.sort(ch);

            String key = new String(ch);

            if(!map.containsKey(key)){
                map.put(key , new ArrayList<>());
            }
            //add str to map
            map.get(key).add(str);
        }
        return new ArrayList<>(map.values());
    }
}