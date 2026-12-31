package ch09;

// #region quote
public record Quote(String store, int price, int shipping, boolean inStock) {
    public int total() {
        return price + shipping;
    }
}
// #endregion
