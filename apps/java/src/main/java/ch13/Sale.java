package ch13;

// #region sale
public record Sale(String store, String title, int quantity, int price) {
    public int amount() {
        return quantity * price;
    }
}
// #endregion
