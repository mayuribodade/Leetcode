class Solution {
    public boolean checkIfPangram(String sentence) {
        int[] frq = new int[26];

        for(char ch : sentence.toCharArray()){
            frq[ch-'a']++;
        }
        for(int i=0 ; i<26 ; i++){
            if(frq[i] == 0){
                return false;
            }
        }
        return true;
    }
}