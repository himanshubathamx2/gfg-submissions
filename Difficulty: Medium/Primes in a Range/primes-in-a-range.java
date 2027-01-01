class Solution {
    
    public List<Integer> primeRange(int l, int r) {
        int prime[] = new int[r + 1];
        for (int i = 2; i <= r; i++) {
            prime[i] = 1;
        }

        for (int i = 2; i * i <= r; i++) {
            if (prime[i] == 1) {
                for (int j = i * i; j <= r; j += i) {
                    prime[j] = 0;
                }
            }
        }
        
        List<Integer> ans = new ArrayList<>();
        // for (int i = Math.max(2, l); i <= r; i++) {
        //     if (prime[i] == 1) {
        //         ans.add(i);
        //     }
        // }
        for(int i=l; i<=r; i++){
            if(prime[i] == 1)
                ans.add(i);
        }
        return ans;
    }

}