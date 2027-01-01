class Solution {
    static ArrayList<Integer> leaders(int arr[]) {
        int n = arr.length;
        int max = arr[n-1];
        ArrayList<Integer> ans = new ArrayList<>();
        ans.add(max);
        for(int i=n-2; i>=0; i--){
            if(arr[i] >= max){
                ans.add(arr[i]);
                max = arr[i];
            }
        }
        Collections.reverse(ans);
        return ans;
    }
}
