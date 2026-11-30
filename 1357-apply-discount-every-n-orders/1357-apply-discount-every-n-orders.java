class Cashier {
    public int n;
    public int discount;
    public int count;
    public int[] price;

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discount = discount;
        this.count = 0;
        this.price = new int[201];
        for (int i = 0; i < products.length; i++) {
            price[products[i]] = prices[i];
        }
    }

    public double getBill(int[] product, int[] amount) {
        count++;
        long total = 0;
        for (int i = 0; i < product.length; i++) {
            total += (long) price[product[i]] * amount[i];
        }
        if (count % n == 0) {
            return total * (100 - discount) / 100.0;
        }
        return (double) total;
    }
}