class Solution {
    public int numberOfBeams(String[] bank) {
       // List<Integer> list = new ArrayList<>();
       int sum = 0 ;
       int prevcount = 0;
        for(String s : bank){
            int currcount = 0 ;

            for(char ch : s.toCharArray()){
                if(ch == '1') currcount++;
            }
            if(currcount > 0 ) {
                sum += prevcount * currcount;
                prevcount = currcount;
            }
        }
        return sum;
    }
}