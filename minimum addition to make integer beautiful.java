class Solution {
    public long makeIntegerBeautiful(long n, int target) {
        long original=n;
        long place=1;
        while(true){
        long sum=0;
        long temp=n;
        while(temp>0){
         sum+=temp%10;
         temp/=10;
        }
        if(sum<=target){
            return n-original;
        }
    long digit=(n/place)%10;
    n=n+(10-digit)*place;
    place*=10;
        }
    }
}
