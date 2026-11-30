class Solution {
    public int countGoodSubstrings(String s) {
        int count = 0 ;

        for(int i=0 ; i<s.length()-2 ; i++){
            char first = s.charAt(i);
            char sec = s.charAt(i+1);
            char third = s.charAt(i+2);
 
            HashSet<Character> set = new HashSet<>();

            set.add(first);
            set.add(sec);
            set.add(third);

            if(set.size() == 3) count++;            
        }
        return count;
    }
}