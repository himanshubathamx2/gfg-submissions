class Solution {
    public int getSecondLargest(int[] arr) {
        int lar = Integer.MIN_VALUE + 1;
        int sec = Integer.MIN_VALUE;
        for(int i=0; i<arr.length; i++){
            if(arr[i] > lar){
                sec = lar;
                lar = arr[i];
            }else if(arr[i] < lar && arr[i] > sec){
                sec = arr[i];
            }
        }
        return sec == Integer.MIN_VALUE + 1 ? -1 : sec;
    }
}