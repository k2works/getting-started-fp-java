use std::collections::HashMap;

// #region balance
pub fn balance(amounts: &[i64]) -> i64 {
    amounts.iter().sum()
}
// #endregion

// #region fewest
const CARDS: [u32; 3] = [400, 300, 100];

pub fn fewest(amount: u32) -> Option<u32> {
    fn solve(rest: u32, known: &mut HashMap<u32, Option<u32>>) -> Option<u32> {
        if rest == 0 {
            return Some(0);
        }
        if let Some(count) = known.get(&rest) {
            return *count;
        }
        let count = CARDS
            .iter()
            .filter(|card| **card <= rest)
            .filter_map(|card| solve(rest - card, known))
            .min()
            .map(|count| count + 1);
        known.insert(rest, count);
        count
    }
    solve(amount, &mut HashMap::new())
}
// #endregion

#[cfg(test)]
mod tests {
    use super::*;

    #[test]
    fn 百万件の履歴でも残高を求められる() {
        // #region balance-use
        assert_eq!(balance(&[5000, -2800, 1000]), 3200);
        assert_eq!(balance(&vec![3; 1_000_000]), 3_000_000);
        // #endregion
        assert_eq!(balance(&[]), 0);
    }

    #[test]
    fn 図書カードの最少の枚数を求める() {
        // #region fewest-use
        assert_eq!(fewest(600), Some(2));
        assert_eq!(fewest(50_000), Some(125));
        assert_eq!(fewest(450), None);
        // #endregion
        assert_eq!(fewest(0), Some(0));
    }
}
