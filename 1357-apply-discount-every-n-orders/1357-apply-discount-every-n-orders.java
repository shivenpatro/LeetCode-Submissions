class Cashier {
    //so for this problem, a supermarket has products with prices, and every nth customer gets a discount percentage off their total bill..
    //when someone comes to pay in getBill, they give us a list of product IDs they bought and how many of each..
    //we need the price of any product ID instantly without searching the whole array every time -> so just put (productId -> price) in a HashMap inside the constructor!
    //also keep a simple counter for how many customers came so far.. whenever counter hits n, reset it back to 0 and apply the discount formula: bill * (100 - discount) / 100.0 (make sure to write 100.0 so java doesnt cut off decimals!)
    int n;
    int discount;
    int customerCount;
    Map<Integer, Integer> priceMap;
    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n; //every nth customer gets the discount
        this.discount = discount; //discount percentage to apply
        this.customerCount = 0; //no customers have come yet
        this.priceMap = new HashMap<>();
        for (int i = 0; i < products.length; i++) {
            priceMap.put(products[i], prices[i]); //save product id -> price so we can look it up in O(1) later
        }
    }
    public double getBill(int[] product, int[] amount) {
        customerCount++; //new customer just came to pay
        double bill = 0.0;
        for (int i = 0; i < product.length; i++) {
            int price = priceMap.get(product[i]); //grab price of this product straight from map
            bill += price * amount[i]; //add (price * quantity) to total bill
        }
        if (customerCount == n) {
            customerCount = 0; //reset counter back to 0 so we can count the next n customers
            bill = bill * ((100 - discount) / 100.0); //apply discount.. 100.0 keeps decimal values accurate instead of integer division
        }
        return bill;
    }
}