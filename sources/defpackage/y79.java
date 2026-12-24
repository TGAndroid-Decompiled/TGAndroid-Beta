package defpackage;

import java.util.Locale;
public final class y79 implements qz7, sz7 {
    public final byte a;
    public final d89 b;

    public y79(d89 d89Var, byte b) {
        this.a = b;
        this.b = d89Var;
    }

    @Override
    public final String c(int i) {
        byte b = this.a;
        d89 d89Var = this.b;
        switch (b) {
            case 0:
                if (d89Var.P) {
                    return wi6.a0("MilesShort", null, 2131748089, Integer.valueOf(i));
                }
                return wi6.a0("KMetersShort", null, 2131748733, Integer.valueOf(i));
            default:
                if (d89Var.P) {
                    if (i == 1) {
                        return wi6.a0("FootsShort", null, 2131750552, 250);
                    }
                    if (i > 1) {
                        i--;
                    }
                    Locale locale = Locale.US;
                    return nu9.k(i, ".");
                } else if (i == 1) {
                    return wi6.a0("MetersShort", null, 2131748104, 50);
                } else {
                    if (i > 1) {
                        i--;
                    }
                    return wi6.a0("MetersShort", null, 2131748104, Integer.valueOf(i * 100));
                }
        }
    }

    @Override
    public final void e(uz7 uz7Var, int i) {
        d89 d89Var = this.b;
        try {
            d89Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        d89Var.c(true);
    }
}
