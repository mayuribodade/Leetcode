class Solution {
    public String[] findWords(String[] words) {
        List<String> list = new ArrayList<>();

        for(String s : words){
            String str = s.toLowerCase();

            String row1 = "qwertyuiop";
            String row2 = "asdfghjkl";
            String row3 = "zxcvbnm";

            int count1=0;
            int count2=0;
            int count3=0;

            for(char ch : str.toCharArray()){
                String flag = String.valueOf(ch);
               if(row1.contains(flag))count1++;

               else if(row2.contains(flag))count2++;

               else if(row3.contains(flag))count3++;
            }

            if(count1 == str.length() ||count2 == str.length()||count3 == str.length()){
                list.add(s);
            }
        }

        return list.toArray(new String[0]);
    }
}