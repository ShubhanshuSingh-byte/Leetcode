class Cashier {
    int counter=0;
    int n, discount;
    HashMap<Integer, Integer> map;
    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discount = discount;
        map = new HashMap<>();
        for(int i=0; i<products.length; i++){
            map.put(products[i], prices[i]);
        }
    }
    
    public double getBill(int[] product, int[] amount) {
        counter++;
        double res = 0;
        for(int i=0; i<product.length; i++){
            res += map.get(product[i])*amount[i];
        }
        if(counter%n==0)
            res = res*(100-discount)/100;
        return res;
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */