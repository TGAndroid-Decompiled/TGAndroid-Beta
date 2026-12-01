package defpackage;

import java.util.Locale;
import org.telegram.messenger.Utilities;
public final class xg0 implements Runnable {
    public final byte a;
    public final cg6 b;
    public final String c;

    public xg0(cg6 cg6Var, String str, byte b) {
        this.a = b;
        this.b = cg6Var;
        this.c = str;
    }

    @Override
    public final void run() {
        Locale locale;
        switch (this.a) {
            case 0:
                cg6 cg6Var = this.b;
                String str = this.c;
                cg6Var.getClass();
                gl.d3(new xg0(cg6Var, str, (byte) 1));
                return;
            default:
                cg6 cg6Var2 = this.b;
                String str2 = this.c;
                Locale locale2 = null;
                cg6Var2.r = null;
                int i = cg6Var2.s + 1;
                cg6Var2.s = i;
                Locale locale3 = ue6.D0().y;
                if (cg6Var2.d) {
                    if (locale3.getLanguage().contains("en")) {
                        locale = locale3;
                        Utilities.e.c(new va7(cg6Var2, locale3, str2, locale, i, (byte) 5));
                        return;
                    }
                    locale2 = Locale.US;
                }
                locale = locale2;
                Utilities.e.c(new va7(cg6Var2, locale3, str2, locale, i, (byte) 5));
                return;
        }
    }
}
