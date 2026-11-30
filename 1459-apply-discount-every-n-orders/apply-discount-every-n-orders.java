class Cashier {
    private int n;
    private int discount;
    private int[] priceByProduct;
    private int customerCount;

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discount = discount;
        this.priceByProduct = new int[201];
        for (int i = 0; i < products.length; i++) {
            priceByProduct[products[i]] = prices[i];
        }
        this.customerCount = 0;
    }

    public double getBill(int[] product, int[] amount) {
        customerCount++;
        double bill = 0;
        for (int i = 0; i < product.length; i++) {
            bill += (double) amount[i] * priceByProduct[product[i]];
        }
        if (customerCount % n == 0) {
            bill = bill * (100 - discount) / 100.0;
        }
        return bill;
    }
}