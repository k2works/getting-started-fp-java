'use strict';

import fs from 'fs';
import path from 'path';

/** 記事（サンプルコードを引用する連載）の置き場 */
const ARTICLE_DIR = path.join('docs', 'article', 'fp-java');

/** 出典を必須にするコードブロックの言語 */
const SOURCE_LANGUAGES = ['java', 'kotlin', 'scala', 'haskell', 'clojure', 'fsharp', 'rust'];

const SOURCE_COMMENT = /^<!-- source: (\S+)#(\S+) -->$/;

/**
 * 行の並びから、共通の字下げを除く
 * @param {string[]} lines
 * @returns {string}
 */
function dedent(lines) {
  const indents = lines.filter((line) => line.trim()).map((line) => line.match(/^ */)[0].length);
  const indent = Math.min(...indents);
  return lines.map((line) => line.slice(indent)).join('\n');
}

/**
 * ソースコードから `#region 名前` と `#endregion` で囲んだ範囲を取り出す
 * @param {string} source
 * @param {string} name
 * @returns {string}
 */
export function extractRegion(source, name) {
  const lines = source.split(/\r?\n/);
  const start = lines.findIndex((line) => line.match(/#region\s+(\S+)/)?.[1] === name);
  if (start < 0) throw new Error(`範囲 ${name} が見つからない`);
  const length = lines.slice(start + 1).findIndex((line) => line.includes('#endregion'));
  if (length < 0) throw new Error(`範囲 ${name} に #endregion がない`);
  return dedent(lines.slice(start + 1, start + 1 + length));
}

/**
 * 記事のコードブロックを、直前の `<!-- source: パス#範囲 -->` が指す実装に置き換える
 * @param {string} markdown
 * @param {(file: string) => string} readFile
 * @returns {{ text: string, errors: string[] }}
 */
export function syncArticle(markdown, readFile) {
  const lines = markdown.split('\n');
  const output = [];
  const errors = [];

  for (let i = 0; i < lines.length; i += 1) {
    output.push(lines[i]);
    const fence = lines[i].match(/^```(\w+)/);
    const source = lines[i].match(SOURCE_COMMENT);

    if (source && !/^```\w+/.test(lines[i + 1] ?? '')) {
      errors.push(`${i + 1} 行目: 出典の直後にコードブロックがない`);
    }
    if (!fence) continue;

    const end = lines.indexOf('```', i + 1);
    if (end < 0) {
      errors.push(`${i + 1} 行目: コードブロックが閉じていない`);
      continue;
    }

    let body = lines.slice(i + 1, end);
    const reference = lines[i - 1]?.match(SOURCE_COMMENT);
    if (reference) {
      try {
        body = extractRegion(readFile(reference[1]), reference[2]).split('\n');
      } catch (error) {
        errors.push(`${i} 行目: ${reference[1]}: ${error.message}`);
      }
    } else if (SOURCE_LANGUAGES.includes(fence[1])) {
      errors.push(`${i + 1} 行目: ${fence[1]} のコードブロックに出典がない`);
    }
    output.push(...body, '```');
    i = end;
  }

  return { text: output.join('\n'), errors };
}

/**
 * 全記事を実装と照合する
 * @param {boolean} write true なら記事を書き換える
 */
function processArticles(write) {
  const problems = [];
  const files = fs.readdirSync(ARTICLE_DIR).filter((file) => file.endsWith('.md'));

  for (const name of files) {
    const file = path.join(ARTICLE_DIR, name);
    const markdown = fs.readFileSync(file, 'utf8');
    const { text, errors } = syncArticle(markdown, (source) => fs.readFileSync(source, 'utf8'));
    problems.push(...errors.map((error) => `${file}: ${error}`));
    if (text === markdown) continue;
    if (write) {
      fs.writeFileSync(file, text);
      console.log(`更新: ${file}`);
    } else {
      problems.push(`${file}: コードが実装と一致しない（gulp article:sync で更新する）`);
    }
  }

  if (problems.length > 0) throw new Error(`記事の照合に失敗\n${problems.join('\n')}`);
  console.log(`照合: ${files.length} 件の記事が実装と一致`);
}

/**
 * 記事とサンプルコードの同期タスクを登録する
 * @param {import('gulp').Gulp} gulp
 */
export default function (gulp) {
  gulp.task('article:sync', async () => processArticles(true));
  gulp.task('article:check', async () => processArticles(false));
}
