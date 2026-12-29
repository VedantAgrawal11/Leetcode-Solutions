class Solution {
    public int findMaximizedCapital(int k, int w, int[] profits, int[] capital) {
        Stock [] arr = new Stock[capital.length];
        PriorityQueue<Stock> pq = new PriorityQueue<>();
        for(int i = 0; i < capital.length; i++) {
            arr[i] = new Stock(profits[i], capital[i]);
        }
        
        Arrays.sort(arr, Stock.BY_CAPITAL);
        
        int i = 0;
        while(k > 0) {
            if(i < capital.length && w >= arr[i].capital) {
                pq.add(arr[i]);
                i++;
            } else {
                if(pq.isEmpty()) return w;
                w += pq.poll().profit;
                k--;
            }
        }
        return w;
    }
}
class Stock implements Comparable<Stock> {
    public int profit;
    public int capital;

    public Stock(int profit, int capital) {
        this.profit = profit;
        this.capital = capital;
    }

    public int compareTo(Stock a) {
        return a.profit - this.profit;
    }

    final static Comparator<Stock> BY_CAPITAL = Comparator.comparingInt(r -> r.capital);
}