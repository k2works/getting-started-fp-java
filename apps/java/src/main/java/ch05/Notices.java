package ch05;

public final class Notices {
    private Notices() {}

    // #region interfaces
    interface Notice {
        default String via() {
            return "店頭の掲示";
        }
    }

    interface MailNotice extends Notice {
        @Override
        default String via() {
            return "メール";
        }
    }

    interface PushNotice extends Notice {
        @Override
        default String via() {
            return "プッシュ通知";
        }
    }
    // #endregion

    // #region classes
    public static class Board implements Notice {}

    public static class Mail implements Notice, MailNotice {}

    public static class Paper {
        public String via() {
            return "手紙";
        }
    }

    public static class Letter extends Paper implements MailNotice {}

    public static class MailAndPush implements MailNotice, PushNotice {
        @Override
        public String via() {
            return MailNotice.super.via() + "と" + PushNotice.super.via();
        }
    }
    // #endregion
}
