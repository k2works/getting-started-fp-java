use std::cmp::Reverse;
use std::collections::BTreeMap;

// #region parse
#[derive(Debug, PartialEq)]
pub struct Sale {
    pub store: String,
    pub amount: u32,
}

pub fn parse(line: &str) -> Result<Sale, String> {
    let columns: Vec<&str> = line.split(',').collect();
    let [store, _, quantity, price] = columns[..] else {
        return Err(format!("列の数が違います: {line}"));
    };
    let number = |text: &str| {
        text.parse::<u32>()
            .map_err(|_| format!("数値ではありません: {line}"))
    };
    Ok(Sale {
        store: store.to_string(),
        amount: number(quantity)? * number(price)?,
    })
}
// #endregion

// #region summarize
#[derive(Debug, PartialEq)]
pub struct Report {
    pub totals: Vec<(String, u32)>,
    pub failures: Vec<String>,
}

pub fn summarize(lines: &[&str]) -> Report {
    let mut by_store: BTreeMap<String, u32> = BTreeMap::new();
    let mut failures = Vec::new();
    for line in lines {
        match parse(line) {
            Ok(sale) => *by_store.entry(sale.store).or_default() += sale.amount,
            Err(reason) => failures.push(reason),
        }
    }
    let mut totals: Vec<_> = by_store.into_iter().collect();
    totals.sort_by_key(|(_, amount)| Reverse(*amount));
    Report { totals, failures }
}
// #endregion

// #region render
pub fn render(report: &Report) -> Vec<String> {
    let total: u32 = report.totals.iter().map(|(_, amount)| amount).sum();
    let stores = report
        .totals
        .iter()
        .map(|(store, amount)| format!("{store}: {amount} 円"));
    ["売上レポート".to_string()]
        .into_iter()
        .chain(stores)
        .chain([
            format!("合計: {total} 円"),
            format!("読めなかった行: {}", report.failures.len()),
        ])
        .collect()
}
// #endregion

#[cfg(test)]
mod tests {
    use super::*;

    // #region lines
    const LINES: [&str; 5] = [
        "駅前店,ラムダの森,2,2800",
        "港町店,再帰の庭,1,2200",
        "港町店,ラムダの森",
        "港町店,合成の丘,2,3200",
        "駅前店,遅延の海,二,1800",
    ];
    // #endregion

    #[test]
    fn 一行を売上に変える() {
        // #region parse-use
        assert_eq!(
            parse("駅前店,ラムダの森,2,2800"),
            Ok(Sale {
                store: "駅前店".to_string(),
                amount: 5600
            })
        );
        assert_eq!(
            parse("駅前店,遅延の海,二,1800"),
            Err("数値ではありません: 駅前店,遅延の海,二,1800".to_string())
        );
        // #endregion
    }

    #[test]
    fn 店ごとの売上と読めなかった行をまとめる() {
        // #region summarize-use
        let report = summarize(&LINES);
        assert_eq!(
            report.totals,
            [("港町店".to_string(), 8600), ("駅前店".to_string(), 5600)]
        );
        assert_eq!(
            report.failures,
            [
                "列の数が違います: 港町店,ラムダの森",
                "数値ではありません: 駅前店,遅延の海,二,1800"
            ]
        );
        // #endregion
        let tie = summarize(&["C 店,型と証明,1,1000", "A 店,型と証明,1,1000"]);
        assert_eq!(tie.totals[0].0, "A 店");
    }

    #[test]
    fn レポートを文章にする() {
        // #region render-use
        assert_eq!(
            render(&summarize(&LINES)),
            [
                "売上レポート",
                "港町店: 8600 円",
                "駅前店: 5600 円",
                "合計: 14200 円",
                "読めなかった行: 2"
            ]
        );
        // #endregion
    }
}
