class Solution {
    public List<String> commonChars(String[] words) {
        List<String> list = new ArrayList<>();

        int[] frq = new int[26];
        String s1 = words[0];

        for(char ch : s1.toCharArray()){
            frq[ch - 'a']++;
        }
        for(int i=1 ; i<words.length ; i++){
            String s = words[i];
            int[] virtual = new int[26];
            for(char ch : s.toCharArray()){
              virtual[ch - 'a']++;
            }
            for(int j=0 ; j<26 ; j++){
                int min = Math.min(frq[j],virtual[j]);
                frq[j] = min;
            }
        }
        for(int k=0 ; k<26 ; k++){
            while(frq[k] !=0 && frq[k]-->0){
                char ch = (char)(k + 'a');
                list.add(String.valueOf(ch));
            }
        }
        return list;
    }
}