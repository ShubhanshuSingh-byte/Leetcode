class ProductOfNumbers {
    List<Integer> product = new ArrayList<>();
    int zero=0;
    public ProductOfNumbers() {
        product.add(1);
    }
    
    public void add(int num) {
        if(num==0){
            product.add(1);
            zero = product.size()-1;
        }
        else{
            product.add(product.get(product.size()-1)*num);
        }
    }
    
    public int getProduct(int k) {
        int n = product.size()-1;
        if(zero>=n-k+1) return 0;
        return product.get(n)/product.get(n-k);
    }
}

/**
 * Your ProductOfNumbers object will be instantiated and called as such:
 * ProductOfNumbers obj = new ProductOfNumbers();
 * obj.add(num);
 * int param_2 = obj.getProduct(k);
 */