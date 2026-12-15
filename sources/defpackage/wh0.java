package defpackage;

import java.util.Locale;
import org.telegram.messenger.Utilities;
public final class wh0 implements Runnable {
    public final byte a;
    public final qj6 b;
    public final String c;

    public wh0(qj6 qj6Var, String str, byte b) {
        this.a = b;
        this.b = qj6Var;
        this.c = str;
    }

    @Override
    public final void run() {
        Locale locale;
        switch (this.a) {
            case 0:
                qj6 qj6Var = this.b;
                String str = this.c;
                qj6Var.getClass();
                bm.f3(new wh0(qj6Var, str, (byte) 1));
                return;
            default:
                qj6 qj6Var2 = this.b;
                String str2 = this.c;
                Locale locale2 = null;
                qj6Var2.r = null;
                int i = qj6Var2.s + 1;
                qj6Var2.s = i;
                Locale locale3 = ii6.D0().y;
                if (qj6Var2.d) {
                    if (locale3.getLanguage().contains("en")) {
                        locale = locale3;
                        Utilities.e.b(new be7(qj6Var2, locale3, str2, locale, i, (byte) 5));
                        return;
                    }
                    locale2 = Locale.US;
                }
                locale = locale2;
                Utilities.e.b(new be7(qj6Var2, locale3, str2, locale, i, (byte) 5));
                return;
        }
    }
}
