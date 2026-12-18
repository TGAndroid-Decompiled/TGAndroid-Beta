package defpackage;

import java.util.Locale;
public final class wc9 implements o48, q48 {
    public final byte a;
    public final bd9 b;

    public wc9(bd9 bd9Var, byte b) {
        this.a = b;
        this.b = bd9Var;
    }

    @Override
    public final String c(int i) {
        byte b = this.a;
        bd9 bd9Var = this.b;
        switch (b) {
            case 0:
                if (bd9Var.S) {
                    return on6.a0("MilesShort", null, 2131748102, Integer.valueOf(i));
                }
                return on6.a0("KMetersShort", null, 2131748746, Integer.valueOf(i));
            default:
                if (bd9Var.S) {
                    if (i == 1) {
                        return on6.a0("FootsShort", null, 2131750555, 250);
                    }
                    if (i > 1) {
                        i--;
                    }
                    Locale locale = Locale.US;
                    return le9.l(i, ".");
                } else if (i == 1) {
                    return on6.a0("MetersShort", null, 2131748117, 50);
                } else {
                    if (i > 1) {
                        i--;
                    }
                    return on6.a0("MetersShort", null, 2131748117, Integer.valueOf(i * 100));
                }
        }
    }

    @Override
    public final void h(s48 s48Var, int i) {
        bd9 bd9Var = this.b;
        try {
            bd9Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        bd9Var.c(true);
    }
}
