class Solution {
    public int countPoints(String rings) {
        HashSet<Integer> setR = new HashSet<>();
        HashSet<Integer> setB = new HashSet<>();
        HashSet<Integer> setG = new HashSet<>();

        for(int i=0 ; i<rings.length()-1 ; i++){
            char ch = rings.charAt(i);
            char ch2 = rings.charAt(i+1);
            if(ch == 'B'){
                setB.add(ch2 - '0');
            }
            else if(ch == 'G'){
                setG.add(ch2 - '0');
            }
            else{
                setR.add(ch2 - '0');
            }
            i++;
        }
        int count = 0 ;

        for(int i=0 ; i<=9 ; i++){
            if(setB.contains(i) && setG.contains(i) && setR.contains(i)){
                count++;
            }
        }
        return count;
    }
}