class Solution {
    public String mergeAlternately(String word1, String word2) {
        StringBuilder a=new StringBuilder();
        int i=0,j=0,x=word1.length(),y=word2.length();
        while(i<x&&j<y)
        {
            a.append(word1.charAt(i));
            i++;
            a.append(word2.charAt(j));
            j++;
        }
        while(i<x)
            {
                a.append(word1.charAt(i));
                i++;
            }
        while(j<y)
            {
                a.append(word2.charAt(j));
                j++;
            }
        return a.toString();
    }
}