class Cashier {

    int pos = 0; // pos++ for each customer, and if pos % n == 0 -> give discount
    HashMap<Integer, Integer> catalog = new HashMap<>();
    int discount = 0;
    int n = 0;

    public Cashier(int n, int discount, int[] products, int[] prices) {
        for(int i = 0; i<products.length; i++){
            catalog.put(products[i], prices[i]);
        }
        this.discount = discount; 
        this.n = n;
    }
    
    public double getBill(int[] product, int[] amount) {
        pos++;
        double total = 0.0;

        for(int i = 0; i<product.length; i++){
            total += (double) amount[i] * (double) catalog.get(product[i]);
        }
        if(pos % n == 0){
            total = total * ((100.0 - discount) / 100.0);
        }
        return total;
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */