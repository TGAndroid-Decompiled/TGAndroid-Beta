package defpackage;

import java.util.Locale;
import org.telegram.messenger.Utilities;
public final class wh0 implements Runnable {
    public final byte a;
    public final ri6 b;
    public final String c;

    public wh0(ri6 ri6Var, String str, byte b) {
        this.a = b;
        this.b = ri6Var;
        this.c = str;
    }

    @Override
    public final void run() {
        Locale locale;
        switch (this.a) {
            case 0:
                ri6 ri6Var = this.b;
                String str = this.c;
                ri6Var.getClass();
                am.f3(new wh0(ri6Var, str, (byte) 1));
                return;
            default:
                ri6 ri6Var2 = this.b;
                String str2 = this.c;
                Locale locale2 = null;
                ri6Var2.r = null;
                int i = ri6Var2.s + 1;
                ri6Var2.s = i;
                Locale locale3 = jh6.D0().y;
                if (ri6Var2.d) {
                    if (locale3.getLanguage().contains("en")) {
                        locale = locale3;
                        Utilities.e.b(new ad7(ri6Var2, locale3, str2, locale, i, (byte) 5));
                        return;
                    }
                    locale2 = Locale.US;
                }
                locale = locale2;
                Utilities.e.b(new ad7(ri6Var2, locale3, str2, locale, i, (byte) 5));
                return;
        }
    }
}
