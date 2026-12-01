class Solution {
    public int numberOfBeams(String[] bank) {
        List<Integer> list = new ArrayList<>();

        for(String s : bank){
            int count = 0 ;

            for(char ch : s.toCharArray()){
                if(ch == '1') count++;
            }
            if(count !=0 ) list.add(count);
        }
        int sum = 0 ;
        if(list.size()<=1)return 0;

        for(int i=0 ; i<list.size()-1 ;i++){
            sum += list.get(i)*list.get(i+1);
        }
        return sum;
    }
}