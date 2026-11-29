class Solution {
    public String[] uncommonFromSentences(String s1, String s2) {
        HashMap<String, Integer> map = new HashMap<>();

        for(String ss : s1.split(" ")){
            map.put(ss , map.getOrDefault(ss,0)+1);
        }
         for(String ss2 : s2.split(" ")){
            map.put(ss2 , map.getOrDefault(ss2,0)+1);
        }
        List<String> list = new ArrayList<>();

        for(String key : map.keySet()){
            if(map.get(key) == 1){
                list.add(key);
            }
        }
        return list.toArray(new String[0]);
    }
}