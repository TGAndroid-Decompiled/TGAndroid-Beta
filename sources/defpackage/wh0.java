package defpackage;

import java.util.Locale;
import org.telegram.messenger.Utilities;
public final class wh0 implements Runnable {
    public final byte a;
    public final nj6 b;
    public final String c;

    public wh0(nj6 nj6Var, String str, byte b) {
        this.a = b;
        this.b = nj6Var;
        this.c = str;
    }

    @Override
    public final void run() {
        Locale locale;
        switch (this.a) {
            case 0:
                nj6 nj6Var = this.b;
                String str = this.c;
                nj6Var.getClass();
                bm.f3(new wh0(nj6Var, str, (byte) 1));
                return;
            default:
                nj6 nj6Var2 = this.b;
                String str2 = this.c;
                Locale locale2 = null;
                nj6Var2.r = null;
                int i = nj6Var2.s + 1;
                nj6Var2.s = i;
                Locale locale3 = fi6.D0().y;
                if (nj6Var2.d) {
                    if (locale3.getLanguage().contains("en")) {
                        locale = locale3;
                        Utilities.e.b(new xd7(nj6Var2, locale3, str2, locale, i, (byte) 5));
                        return;
                    }
                    locale2 = Locale.US;
                }
                locale = locale2;
                Utilities.e.b(new xd7(nj6Var2, locale3, str2, locale, i, (byte) 5));
                return;
        }
    }
}
