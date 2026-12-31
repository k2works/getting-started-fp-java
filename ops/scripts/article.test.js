'use strict';

import test from 'node:test';
import assert from 'node:assert/strict';
import { extractRegion, syncArticle } from './article.js';

const SOURCE = `package ch01;

class Books {
    // #region total
    int total() {

        return 1;
    }
    // #endregion
}
`;

const read = (file) => {
  if (file !== 'Books.java') throw new Error(`ファイルがない: ${file}`);
  return SOURCE;
};

const TOTAL = 'int total() {\n\n    return 1;\n}';
const article = (code) => `前\n\n<!-- source: Books.java#total -->\n\`\`\`java\n${code}\n\`\`\`\n\n後\n`;

test('範囲の中身を、共通の字下げを除いて取り出す', () => {
  assert.equal(extractRegion(SOURCE, 'total'), TOTAL);
});

test('行コメントの記号が違う言語の範囲も取り出す', () => {
  assert.equal(extractRegion('-- #region a\nx = 1\n-- #endregion\n', 'a'), 'x = 1');
  assert.equal(extractRegion(';; #region a\n(def x 1)\n;; #endregion\n', 'a'), '(def x 1)');
});

test('範囲の名前は完全に一致するものだけを選ぶ', () => {
  const source = '// #region total-test\nA\n// #endregion\n// #region total\nB\n// #endregion\n';
  assert.equal(extractRegion(source, 'total'), 'B');
});

test('範囲がない、または閉じていなければエラーにする', () => {
  assert.throws(() => extractRegion(SOURCE, 'nothing'), /nothing/);
  assert.throws(() => extractRegion('// #region a\nx\n', 'a'), /#endregion/);
});

test('記事のコードを実装で置き換える', () => {
  const result = syncArticle(article('古いコード'), read);
  assert.deepEqual(result, { text: article(TOTAL), errors: [] });
});

test('置換文字列の特殊文字を含むコードもそのまま入れる', () => {
  const result = syncArticle(article('古い'), () => "// #region total\n$& $' $1\n// #endregion\n");
  assert.equal(result.text, article("$& $' $1"));
});

test('実装と一致する記事は変わらない', () => {
  assert.equal(syncArticle(article(TOTAL), read).text, article(TOTAL));
});

test('出典のない言語コードブロックをエラーにする', () => {
  const { errors } = syncArticle('```java\nint x;\n```\n', read);
  assert.equal(errors.length, 1);
  assert.match(errors[0], /1 行目.*出典/);
});

test('出力やコマンドのブロックには出典を求めない', () => {
  assert.deepEqual(syncArticle('```text\nPASSED\n```\n\n```bash\nls\n```\n', read).errors, []);
});

test('読めないファイルと、コードブロックが続かない出典をエラーにする', () => {
  assert.equal(syncArticle(article('x').replace('Books.java', 'No.java'), read).errors.length, 1);
  assert.equal(syncArticle('<!-- source: Books.java#total -->\n本文\n', read).errors.length, 1);
});
