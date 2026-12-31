package ch04;

import java.util.List;

// #region book
public record Book(String title, String publisher, int price, int stock, List<String> tags) {}
// #endregion
