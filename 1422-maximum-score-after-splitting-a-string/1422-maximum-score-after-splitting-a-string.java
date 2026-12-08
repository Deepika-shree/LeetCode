
class Solution {
    public int maxScore(String s) {
        int totalone = 0;
        for(int i=0;i<s.length();i++){
            if(s.charAt(i) == '1'){
                totalone++;
            }
        }
        int onecount = 0;
        int zerocount = 0;
        int max = 0;
        for(int i=0;i<s.length()-1;i++){
            if(s.charAt(i) == '1'){
                onecount++;
            }
            else{
                zerocount++;
            }
            int sum = zerocount+(totalone-onecount);
            if(sum>max){
                max = sum;
            }
        }
        return max;

    }
}
