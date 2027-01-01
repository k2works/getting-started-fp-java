---
type: Article
title: "付録 関数型インタフェースと構文の早見表"
description: "Java の関数型インタフェースとラムダ式の構文を、テスト済みのコードと 6 言語との対応表でまとめた早見表"
tags: [article]
status: draft
generated: { by: claude-code/claude-opus-5-6, at: 2026-12-31T12:23:16Z }
---

# 付録 関数型インタフェースと構文の早見表

本編で使った関数型インタフェースと、ラムダ式の書き方をまとめました。Java のコードはすべてテスト済みです。ほかの言語の書き方は、対応表で並べます。

| 本記事の節 | 書籍の節 | 内容 |
| :--- | :--- | :--- |
| A | 付録 A | 4 つの基本の関数型インタフェース |
| B | 付録 B | ラムダ式と、メソッド参照の構文 |
| C | （本連載の追加） | 6 言語の書き方との対応 |

## A. 関数型インタフェース

### 4 つの基本

| インタフェース | 受け取るもの | 返すもの | 呼び出し | 主な使い道 |
| :--- | :--- | :--- | :--- | :--- |
| `Consumer<T>` | `T` | なし | `accept` | `forEach` |
| `Supplier<T>` | なし | `T` | `get` | `orElseGet`、第 7 章の遅延 |
| `Predicate<T>` | `T` | `boolean` | `test` | `filter`、`anyMatch` |
| `Function<T, R>` | `T` | `R` | `apply` | `map`、`comparing` |

#### Consumer

<!-- source: apps/java/src/test/java/appendix/SyntaxTest.java#consumer -->
```java
var printed = new ArrayList<String>();
Consumer<String> print = title -> printed.add(title);

print.accept("ラムダの森");

assertThat(printed).containsExactly("ラムダの森");
```

#### Supplier

<!-- source: apps/java/src/test/java/appendix/SyntaxTest.java#supplier -->
```java
Supplier<String> title = () -> "ラムダの森";

assertThat(title.get()).isEqualTo("ラムダの森");
```

#### Predicate

<!-- source: apps/java/src/test/java/appendix/SyntaxTest.java#predicate -->
```java
Predicate<String> isLong = title -> title.length() > 4;

assertThat(isLong.test("ラムダの森")).isTrue();
assertThat(isLong.negate().test("ラムダの森")).isFalse();
```

`negate`・`and`・`or` で、条件を組み合わせられます。

#### Function

<!-- source: apps/java/src/test/java/appendix/SyntaxTest.java#function -->
```java
Function<String, Integer> length = title -> title.length();

assertThat(length.apply("ラムダの森")).isEqualTo(5);
```

### 派生したインタフェース

| 種類 | 例 | 使う場面 |
| :--- | :--- | :--- |
| 引数が 2 つ | `BiFunction<T, U, R>`、`BiPredicate<T, U>`、`BiConsumer<T, U>` | 2 つの値から計算する |
| 引数と結果が同じ型 | `UnaryOperator<T>`、`BinaryOperator<T>` | `reduce`、規則の合成 |
| 基本型を使う | `IntPredicate`、`IntUnaryOperator`、`ToIntFunction<T>` | `int` をオブジェクトに包む手間を省く |

標準の関数型インタフェースは、どれも検査例外を投げると宣言していません。投げる処理を受け取りたいときは、第 6 章のように自分で定義します。

## B. ラムダ式の構文

### インタフェースを定義する

<!-- source: apps/java/src/test/java/appendix/SyntaxTest.java#define -->
```java
@FunctionalInterface
interface Discount {
    int apply(int price);
}
```

<!-- source: apps/java/src/test/java/appendix/SyntaxTest.java#define-use -->
```java
Discount half = price -> price / 2;

assertThat(half.apply(2_800)).isEqualTo(1_400);
```

抽象メソッドが 1 つだけなら、関数型インタフェースになります。`@FunctionalInterface` を付けると、2 つ目を加えたときにコンパイルエラーで気付けます。

### 引数の書き方

<!-- source: apps/java/src/test/java/appendix/SyntaxTest.java#parameters -->
```java
Supplier<String> none = () -> "引数なし";
IntUnaryOperator typed = (int price) -> price / 2;
IntUnaryOperator inferred = (price) -> price / 2;
IntUnaryOperator bare = price -> price / 2;
BinaryOperator<Integer> two = (price, quantity) -> price * quantity;
BinaryOperator<Integer> unused = (first, _) -> first;
```

| 書き方 | いつ使うか |
| :--- | :--- |
| `() -> …` | 引数がない |
| `price -> …` | 引数が 1 つ。丸カッコを省ける |
| `(price, quantity) -> …` | 引数が 2 つ以上。丸カッコが必要 |
| `(int price) -> …` | 型を明示する。丸カッコが必要で、すべての引数に型を書く |
| `(first, _) -> …` | 使わない引数がある（Java 22 以降） |

### ふつうの引数と一緒に渡す

<!-- source: apps/java/src/test/java/appendix/SyntaxTest.java#mixed -->
```java
var total = Stream.of(2_800, 2_200).reduce(500, (sum, price) -> sum + price);

assertThat(total).isEqualTo(5_500);
```

### 変数に入れる、複数の行で書く

<!-- source: apps/java/src/test/java/appendix/SyntaxTest.java#store -->
```java
Predicate<String> isLong = title -> title.length() > 4;
Function<String, String> label = title -> {
    var mark = isLong.test(title) ? "長い" : "短い";
    return title + "（" + mark + "）";
};

assertThat(label.apply("ラムダの森")).isEqualTo("ラムダの森（長い）");
```

波カッコを使うと、`return` が必要になります。第 12 章のとおり、長くなったらメソッドに分けます。

### ラムダ式を返す

<!-- source: apps/java/src/test/java/appendix/SyntaxTest.java#return -->
```java
static Predicate<String> longerThan(int length) {
    return title -> title.length() > length;
}
```

<!-- source: apps/java/src/test/java/appendix/SyntaxTest.java#return-use -->
```java
assertThat(longerThan(4).test("ラムダの森")).isTrue();

Function<Integer, Predicate<String>> longer = length -> title -> title.length() > length;
assertThat(longer.apply(4).test("ラムダの森")).isTrue();
```

返されたラムダ式は、外側の `length` を捕捉します。捕捉できるのは、書き換えられることのない局所変数だけです。

### メソッド参照

<!-- source: apps/java/src/test/java/appendix/SyntaxTest.java#references -->
```java
var printed = new ArrayList<String>();

Function<String, Integer> length = String::length;  // title -> title.length()
Function<String, Integer> parse = Integer::parseInt;  // text -> Integer.parseInt(text)
Consumer<String> print = printed::add;  // title -> printed.add(title)
BinaryOperator<String> join = String::concat;  // (a, b) -> a.concat(b)
BinaryOperator<Integer> larger = Integer::max;  // (a, b) -> Integer.max(a, b)
Function<String, Book> create = Book::new;  // title -> new Book(title)
```

| 種類 | 書き方 | ラムダ式で書くと |
| :--- | :--- | :--- |
| 引数のインスタンスメソッド | `String::length` | `title -> title.length()` |
| `static` メソッド | `Integer::parseInt` | `text -> Integer.parseInt(text)` |
| 決まったオブジェクトのメソッド | `printed::add` | `title -> printed.add(title)` |
| 2 引数で、1 つ目のメソッドを呼ぶ | `String::concat` | `(a, b) -> a.concat(b)` |
| 2 引数を `static` メソッドに渡す | `Integer::max` | `(a, b) -> Integer.max(a, b)` |
| コンストラクター | `Book::new` | `title -> new Book(title)` |

`String::length` と `Integer::parseInt` は、形が同じでも働きが違います。前者は引数に対してメソッドを呼び、後者は引数をメソッドに渡します。

### 関数を合成する

<!-- source: apps/java/src/test/java/appendix/SyntaxTest.java#compose -->
```java
IntUnaryOperator discount = price -> price * 90 / 100;
IntUnaryOperator shipping = price -> price + 500;

assertThat(discount.andThen(shipping).applyAsInt(1_000)).isEqualTo(1_400);
assertThat(discount.compose(shipping).applyAsInt(1_000)).isEqualTo(1_350);
assertThat(List.of(discount, shipping).stream()
    .reduce(IntUnaryOperator.identity(), IntUnaryOperator::andThen).applyAsInt(1_000)).isEqualTo(1_400);
```

`f.andThen(g)` は `f` が先、`f.compose(g)` は `g` が先です。迷ったら、読む順に並ぶ `andThen` にそろえます。

## C. 6 言語との対応

### 関数の型

| Java | Kotlin | Scala | Haskell | F# | Rust |
| :--- | :--- | :--- | :--- | :--- | :--- |
| `Consumer<T>` | `(T) -> Unit` | `T => Unit` | `t -> IO ()` | `'T -> unit` | `Fn(T)` |
| `Supplier<T>` | `() -> T` | `() => T` | （値そのもの） | `unit -> 'T` | `Fn() -> T` |
| `Predicate<T>` | `(T) -> Boolean` | `T => Boolean` | `t -> Bool` | `'T -> bool` | `Fn(&T) -> bool` |
| `Function<T, R>` | `(T) -> R` | `T => R` | `t -> r` | `'T -> 'R` | `Fn(T) -> R` |

Clojure は、関数の型を書きません。Haskell は遅延が既定なので、`Supplier` に当たる包みが要りません。Rust には、捕捉した値の使い方によって `Fn`・`FnMut`・`FnOnce` の 3 つがあります。

### ラムダ式

| 言語 | 引数 1 つ | 引数 2 つ | 複数の行 |
| :--- | :--- | :--- | :--- |
| Java | `t -> t.length()` | `(a, b) -> a * b` | `{ … return x; }` |
| Kotlin | `{ it.length }` | `{ a, b -> a * b }` | 最後の式が結果 |
| Scala | `_.length` | `(a, b) => a * b` | 最後の式が結果 |
| Haskell | `\t -> length t` | `\a b -> a * b` | `let … in …` |
| Clojure | `#(count %)` | `#(* %1 %2)` | 最後の式が結果 |
| F# | `fun t -> t.Length` | `fun a b -> a * b` | 最後の式が結果 |
| Rust | <code>&#124;t&#124; t.len()</code> | <code>&#124;a, b&#124; a * b</code> | `{ … }` の最後の式が結果 |

### メソッド参照とコンストラクター

| 言語 | 長さを取り出す | 値を作る |
| :--- | :--- | :--- |
| Java | `String::length` | `Book::new` |
| Kotlin | `String::length` | `::Book` |
| Scala | `_.length` | `Book(_)` |
| Haskell | `length` | `Book` |
| Clojure | `count` | `->Book` |
| F# | `_.Length` | `Book` |
| Rust | `str::len` | `Book`（フィールドに名前のない構造体） |

### 関数を返す、合成する

| 言語 | 長さの条件を作る | `f` の後に `g` |
| :--- | :--- | :--- |
| Java | `length -> title -> title.length() > length` | `f.andThen(g)` |
| Kotlin | `{ n: Int -> { t: String -> t.length > n } }` | `{ g(f(it)) }` |
| Scala | `(n: Int) => (t: String) => t.length > n` | `f andThen g` |
| Haskell | `\n t -> length t > n` | `g . f` |
| Clojure | `(fn [n] (fn [t] (> (count t) n)))` | `(comp g f)` |
| F# | `fun n (t: string) -> t.Length > n` | `f >> g` |
| Rust | <code>&#124;n&#124; move &#124;t: &amp;str&#124; t.len() > n</code> | <code>&#124;x&#124; g(f(x))</code> |

Haskell と F# では、引数が 2 つの関数に 1 つだけ渡すと、残りを待つ関数になります。関数を返す書き方を、特別に覚える必要がありません。

言語ごとの特徴は、[総合比較](./comparison.md) にまとめています。
