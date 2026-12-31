package ch05;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class NoticeTest {

    // #region notice-test
    @Test
    @DisplayName("実装しなければ、デフォルトメソッドを引き継ぐ")
    void inherited() {
        assertThat(new Notices.Board().via()).isEqualTo("店頭の掲示");
    }

    @Test
    @DisplayName("より具体的なインタフェースのデフォルトメソッドを優先する")
    void mostSpecific() {
        assertThat(new Notices.Mail().via()).isEqualTo("メール");
    }

    @Test
    @DisplayName("クラスのメソッドは、デフォルトメソッドより優先される")
    void classWins() {
        assertThat(new Notices.Letter().via()).isEqualTo("手紙");
    }

    @Test
    @DisplayName("同じ立場の 2 つが衝突したら、クラスで決める")
    void conflict() {
        assertThat(new Notices.MailAndPush().via()).isEqualTo("メールとプッシュ通知");
    }
    // #endregion
}
