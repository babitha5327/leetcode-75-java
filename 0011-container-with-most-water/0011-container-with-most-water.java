class Solution {
    public int maxArea(int[] h) {
        int maxi=0;
        int n=h.length;
       int l=0,r=n-1;
       while(l<=r){
        int len=Math.min(h[l],h[r]);
        int b=r-l;
        int area=len*b;
        if(area>maxi) maxi = area;
        if(h[l]<=h[r]) l++;
        else r--;
       }
        return maxi;
    }
}