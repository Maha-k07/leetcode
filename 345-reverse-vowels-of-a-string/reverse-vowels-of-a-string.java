class Solution {
    public String reverseVowels(String s) {
        char[] c = s.toCharArray();
        int i = 0;
        int j = c.length-1;
        while(i<j){
            if("AEIOUaeiou".indexOf(c[i])==-1){
                i++;
            }
            else if("AEIOUaeiou".indexOf(c[j])==-1){
                j--;
            }
            else{
            char temp = c[i];
            c[i]=c[j];
            c[j]=temp;
            i++;
            j--;
            }
        }
        return new String(c);

    }
}