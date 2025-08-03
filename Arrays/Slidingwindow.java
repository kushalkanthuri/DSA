//sliding window techinque
/*
 1.find the window size 
 2.frstly calculate the elements based upo windowsize
 3.then shrink(remove) left pointer and add right pointer to window sum
 4.untill condition becomes false
 */
class Slidingwindow{
    static int maxSum(int arr[], int n, int k)
    {
        int ms=0;
        for(int i=0;i<k;i++){
            ms+=arr[i];
        }
        int ws=ms;
        for(int i=k;i<n;i++){
            ws+=arr[i]-arr[i-k];
            ms=Math.max(ws,ms);
        }
        return ms;
    }
        public static void main(String[] args) {
            int arr[] = { 5,2,-1,0,3};
            int k = 3;
            int n = arr.length;
            System.out.println(maxSum(arr, n, k));
        }
}