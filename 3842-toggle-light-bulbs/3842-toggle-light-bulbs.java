class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        HashMap<Integer ,Integer> map = new HashMap<>();

        for(int i=0 ; i<bulbs.size() ;i++){
            int num = bulbs.get(i);

            if(map.containsKey(num)){
                map.remove(num);
            }
            else{
                map.put(num , 1);
            }
        }
        List<Integer> list = new ArrayList<>();

        for(int n : map.keySet()){
            list.add(n);
        }
        Collections.sort(list);
        return list;
    }
}