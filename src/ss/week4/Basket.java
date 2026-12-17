package ss.week4;

/**
 * A shopping basket. It can hold several of the same product.
 */
public interface Basket {
    /**
     * Returns how many of the given product are in the basket.
     * @param product the name of the product
     * @return the number of times product is in the basket
     */
    //@ ensures \result >= 0;
    //@ pure
    int count(String product);

    /**
     * Returns the total number of products in the basket.
     * @return the number of products
     */
    //@ ensures \result >= 0;
    //@ pure
    int size();

    /**
     * Adds one of the given product to the basket.
     * @param product the name of the product
     */
    /*@
      @ requires product != null;
      @ ensures size() == \old(size()) + 1;
      @ ensures count(product) == \old(count(product)) + 1;
      @ ensures (\forall String otherProduct; count(otherProduct) > 0 & otherProduct != product;
      @ count(otherProduct) == \old(count(otherProduct)));
      @*/
    void add(String product);

    /**
     * Removes one of the given product from the basket.
     * @param product the name of the product; it must be in the basket
     */
    /*@
      @ requires product != null;
      @ requires count(product) > 0;
      @ ensures size() == \old(size()) - 1;
      @ ensures count(product) == \old(count(product)) - 1;
      @ ensures (\forall String otherProduct; count(otherProduct) > 0 & otherProduct != product;
      @ count(otherProduct) == \old(count(otherProduct)));
      @*/
    void remove(String product);
}
