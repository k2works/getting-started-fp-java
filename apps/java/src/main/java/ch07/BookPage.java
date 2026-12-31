package ch07;

import java.util.List;
import java.util.function.Supplier;

// #region book-page
public record BookPage(String title, Supplier<List<String>> recommendations) {}
// #endregion
