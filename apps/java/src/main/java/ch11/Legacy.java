package ch11;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/** 引き継いだ命令型のコード。 */
public final class Legacy {
    private Legacy() {}

    // #region winners
    public static int countWinners(int members) {
        int count = 0;
        for (int number = 1; number <= members; number++) {
            if (number % 7 == 0) {
                count++;
            }
        }
        return count;
    }
    // #endregion

    // #region sale-days
    public static List<Integer> saleDays(int first, int last) {
        List<Integer> days = new ArrayList<>();
        for (int day = first; day <= last; day += 14) {
            days.add(day);
        }
        return days;
    }
    // #endregion

    // #region weeks
    public static int weeksUntil(int budget, int price) {
        int weeks = 0;
        while (true) {
            if (price <= budget) {
                break;
            }
            price = price * 90 / 100;
            weeks++;
        }
        return weeks;
    }
    // #endregion

    // #region recommended
    public static List<String> recommended(List<Item> items) {
        List<String> titles = new ArrayList<>();
        for (Item item : items) {
            if (item.inStock()) {
                titles.add(item.title());
                if (titles.size() == 3) {
                    break;
                }
            }
        }
        return titles;
    }
    // #endregion

    // #region shippable
    public static boolean canShipTogether(List<Item> items) {
        boolean result = true;
        for (Item item : items) {
            if (!item.inStock()) {
                result = false;
            }
        }
        return result;
    }
    // #endregion

    // #region count-sales
    public static int countSales(Path file, String title) throws IOException {
        int count = 0;
        try (var reader = Files.newBufferedReader(file)) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] columns = line.split(",");
                if (columns[1].equals(title)) {
                    count++;
                }
            }
        }
        return count;
    }
    // #endregion

    // #region totals
    public static Map<String, Integer> totalsByStore(List<Sale> sales) {
        Map<String, Integer> totals = new TreeMap<>();
        for (Sale sale : sales) {
            if (!totals.containsKey(sale.store())) {
                totals.put(sale.store(), 0);
            }
            totals.put(sale.store(), totals.get(sale.store()) + sale.amount());
        }
        return totals;
    }
    // #endregion

    // #region pairs
    public static List<String> pairs(List<Item> items, int amount) {
        List<String> pairs = new ArrayList<>();
        for (int i = 0; i < items.size(); i++) {
            for (int j = i + 1; j < items.size(); j++) {
                if (items.get(i).price() + items.get(j).price() == amount) {
                    pairs.add(items.get(i).title() + "・" + items.get(j).title());
                }
            }
        }
        return pairs;
    }
    // #endregion
}
