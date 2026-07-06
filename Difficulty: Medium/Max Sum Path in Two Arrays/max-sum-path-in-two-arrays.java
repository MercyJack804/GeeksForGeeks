class Solution {
    public int maxPathSum(int[] a, int[] b) {
        // code here
        int i=0;
        int j=0;
        
        long SumA = 0;
        long SumB = 0;
        long ans = 0;
        
        while(i<a.length && j<b.length){
            if(a[i]<b[j]){
                SumA += a[i];
                i++;
            }
            else if(a[i]>b[j]){
                SumB += b[j];
                j++;
            }
            else{
                ans += Math.max(SumA, SumB) + a[i];
                SumA = 0;
                SumB = 0;
                i++;
                j++;
            }
        }
        
        while(i<a.length){
            SumA += a[i];
            i++;
        }
        while(j<b.length){
            SumB += b[j];
            j++;
        }
        
        ans += Math.max(SumA, SumB);
        return (int) ans;
    }
}