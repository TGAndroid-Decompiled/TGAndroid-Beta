package defpackage;

import java.util.Locale;
import org.telegram.messenger.Utilities;
public final class wh0 implements Runnable {
    public final byte a;
    public final ek6 b;
    public final String c;

    public wh0(ek6 ek6Var, String str, byte b) {
        this.a = b;
        this.b = ek6Var;
        this.c = str;
    }

    @Override
    public final void run() {
        Locale locale;
        switch (this.a) {
            case 0:
                ek6 ek6Var = this.b;
                String str = this.c;
                ek6Var.getClass();
                bm.g3(new wh0(ek6Var, str, (byte) 1));
                return;
            default:
                ek6 ek6Var2 = this.b;
                String str2 = this.c;
                Locale locale2 = null;
                ek6Var2.r = null;
                int i = ek6Var2.s + 1;
                ek6Var2.s = i;
                Locale locale3 = wi6.D0().y;
                if (ek6Var2.d) {
                    if (locale3.getLanguage().contains("en")) {
                        locale = locale3;
                        Utilities.e.b(new ef7(ek6Var2, locale3, str2, locale, i, (byte) 5));
                        return;
                    }
                    locale2 = Locale.US;
                }
                locale = locale2;
                Utilities.e.b(new ef7(ek6Var2, locale3, str2, locale, i, (byte) 5));
                return;
        }
    }
}
