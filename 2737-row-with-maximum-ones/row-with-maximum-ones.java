class Solution {
    public int[] rowAndMaximumOnes(int[][] mat) {
        int[] a=new int[2];
        int max=Integer.MIN_VALUE,n=mat.length;
        int m=(n>0)?mat[0].length:0;
        int ans=0;
        for(int i=0;i<n;i++)
        {
            int c=0;
            for(int j=0;j<m;j++)
            {
                if(mat[i][j]==1) c++;
            }
            if(c>max)
            {
                max=c;
                ans=i;
            }
        }
        a[0]=ans;
        a[1]=max;
        return a;
    }
}