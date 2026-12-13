// Last updated: 12/13/2026, 9:18:07 AM
class Cashier {
    private final int n;
    private final int discount;
    private int c=0;
    private final Map<Integer,Integer> map=new HashMap<>();
    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n=n;
        this.discount=discount;
        for(int i=0;i<prices.length;i++){
            map.put(products[i],prices[i]);
        }
    }
    
    public double getBill(int[] product, int[] amount) {
        c++;
        long bill=0;
        for(int i=0;i<product.length;i++){
            bill+=(long)map.get(product[i])*amount[i];
        }
        if(c%n==0){
            return bill*(100-discount)/100.0;
        }
        return bill;
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */