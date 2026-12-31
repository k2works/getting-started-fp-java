use std::cell::RefCell;
use std::fs::File;
use std::io::{self, BufWriter, Write};
use std::path::Path;
use std::sync::Mutex;

pub struct Sale {
    pub title: String,
    pub amount: u32,
}

// #region write-sales
pub fn write_sales(file: &Path, sales: &[Sale]) -> io::Result<()> {
    let mut writer = BufWriter::new(File::create(file)?);
    for sale in sales {
        writeln!(writer, "{},{}", sale.title, sale.amount)?;
    }
    writer.flush()
}
// #endregion

// #region around
pub struct Shop<'a> {
    log: &'a RefCell<Vec<&'static str>>,
}

impl<'a> Shop<'a> {
    pub fn open(log: &'a RefCell<Vec<&'static str>>) -> Self {
        log.borrow_mut().push("開店");
        Shop { log }
    }
}

impl Drop for Shop<'_> {
    fn drop(&mut self) {
        self.log.borrow_mut().push("閉店");
    }
}
// #endregion

// #region reserve
pub struct Stock {
    remaining: Mutex<u32>,
}

impl Stock {
    pub fn new(initial: u32) -> Self {
        Stock {
            remaining: Mutex::new(initial),
        }
    }

    pub fn reserve(&self, quantity: u32) -> bool {
        let mut remaining = self.remaining.lock().unwrap();
        let enough = *remaining >= quantity;
        if enough {
            *remaining -= quantity;
        }
        enough
    }

    pub fn remaining(&self) -> u32 {
        *self.remaining.lock().unwrap()
    }
}
// #endregion

#[cfg(test)]
mod tests {
    use super::*;
    use std::panic::{AssertUnwindSafe, catch_unwind};
    use std::{env, fs, process, thread};

    #[test]
    fn 売上を1行ずつ書き出す() {
        let file = env::temp_dir().join(format!("sales-{}.csv", process::id()));
        let sales = [("ラムダの森", 2800), ("型と証明", 5200)].map(|(title, amount)| Sale {
            title: title.to_string(),
            amount,
        });

        write_sales(&file, &sales).unwrap();

        let content = fs::read_to_string(&file).unwrap();
        assert_eq!(content, "ラムダの森,2800\n型と証明,5200\n");
        fs::remove_file(&file).unwrap();
    }

    #[test]
    fn パニックが起きても閉店を記録する() {
        // #region around-use
        let log = RefCell::new(vec![]);

        {
            let _shop = Shop::open(&log);
            log.borrow_mut().push("販売");
        }
        let result = catch_unwind(AssertUnwindSafe(|| {
            let _shop = Shop::open(&log);
            panic!("停電");
        }));

        assert!(result.is_err());
        assert_eq!(*log.borrow(), ["開店", "販売", "閉店", "開店", "閉店"]);
        // #endregion
    }

    #[test]
    fn 同時に注文しても在庫より多くは引き当てない() {
        let stock = Stock::new(10);

        let accepted = thread::scope(|scope| {
            let orders: Vec<_> = (0..100).map(|_| scope.spawn(|| stock.reserve(1))).collect();
            orders
                .into_iter()
                .filter_map(|order| order.join().ok())
                .filter(|&reserved| reserved)
                .count()
        });

        assert_eq!(accepted, 10);
        assert_eq!(stock.remaining(), 0);
    }
}
