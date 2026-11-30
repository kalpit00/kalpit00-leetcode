// Last updated: 11/30/2026, 1:36:30 AM
1class Cashier {
2
3    private Map<Integer, Integer> price;
4    private int n;
5    private int discount;
6    private int customId;
7
8    public Cashier(int n, int discount, int[] products, int[] prices) {
9        this.n = n;
10        this.discount = discount;
11        this.customId = 0;
12        this.price = new HashMap<>();
13
14        for (int i = 0; i < products.length; i++) {
15            price.put(products[i], prices[i]);
16        }
17    }
18
19    public double getBill(int[] product, int[] amount) {
20        customId++;
21        double payment = 0.0;
22
23        for (int i = 0; i < product.length; i++) {
24            payment += price.get(product[i]) * amount[i];
25        }
26
27        if (customId % n == 0) {
28            payment -= (payment * discount) / 100.0;
29        }
30
31        return payment;
32    }
33}