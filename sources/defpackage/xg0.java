package defpackage;

import java.util.Locale;
import org.telegram.messenger.Utilities;
public final class xg0 implements Runnable {
    public final byte a;
    public final dg6 b;
    public final String c;

    public xg0(dg6 dg6Var, String str, byte b) {
        this.a = b;
        this.b = dg6Var;
        this.c = str;
    }

    @Override
    public final void run() {
        Locale locale;
        switch (this.a) {
            case 0:
                dg6 dg6Var = this.b;
                String str = this.c;
                dg6Var.getClass();
                gl.d3(new xg0(dg6Var, str, (byte) 1));
                return;
            default:
                dg6 dg6Var2 = this.b;
                String str2 = this.c;
                Locale locale2 = null;
                dg6Var2.r = null;
                int i = dg6Var2.s + 1;
                dg6Var2.s = i;
                Locale locale3 = ve6.D0().y;
                if (dg6Var2.d) {
                    if (locale3.getLanguage().contains("en")) {
                        locale = locale3;
                        Utilities.e.c(new va7(dg6Var2, locale3, str2, locale, i, (byte) 5));
                        return;
                    }
                    locale2 = Locale.US;
                }
                locale = locale2;
                Utilities.e.c(new va7(dg6Var2, locale3, str2, locale, i, (byte) 5));
                return;
        }
    }
}
