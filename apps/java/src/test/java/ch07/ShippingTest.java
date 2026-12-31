package ch07;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class ShippingTest {

    // #region check
    private final List<String> log = new ArrayList<>();

    private boolean check(String name, boolean result) {
        log.add(name);
        return result;
    }
    // #endregion

    // #region eager-test
    @Test
    @DisplayName("値で渡すと、在庫がなくても配送先を照会する")
    void eager() {
        var result = Shipping.canShipEagerly(check("在庫", false), check("配送先", true));

        assertThat(result).isFalse();
        assertThat(log).containsExactly("在庫", "配送先");
    }
    // #endregion

    // #region lazy-test
    @Test
    @DisplayName("関数で渡すと、在庫がなければ配送先を照会しない")
    void lazy() {
        var result = Shipping.canShip(() -> check("在庫", false), () -> check("配送先", true));

        assertThat(result).isFalse();
        assertThat(log).containsExactly("在庫");
    }
    // #endregion

    @Test
    @DisplayName("在庫があれば、配送先も照会する")
    void bothChecked() {
        assertThat(Shipping.canShip(() -> check("在庫", true), () -> check("配送先", true))).isTrue();
        assertThat(log).containsExactly("在庫", "配送先");
    }
}
