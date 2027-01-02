class Item{
    int val;
    int wt;
    Item(int val, int wt){
        this.val = val;
        this.wt = wt;
    }
}

class Solution {
    public double fractionalKnapsack(int[] val, int[] wt, int capacity) {
        int n = val.length;
        Item[] items = new Item[n];
        for(int i=0; i<n; i++){
            Item item = new Item(val[i], wt[i]);
            items[i] = item;
        }
        Arrays.sort(items, (i1, i2)->{
            double a = i1.val / (double)i1.wt;
            double b = i2.val / (double)i2.wt;
            return Double.compare(b, a);
        });
        
        int filled = 0;
        double ans = 0;
        for(Item item : items){
            if(filled + item.wt <= capacity){
                ans += item.val;
                filled += item.wt;
            }else{
                ans += item.val * (capacity - filled) / (double)item.wt;
                break;
            }
        }
        return ans;
    }
}