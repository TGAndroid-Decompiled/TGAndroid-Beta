package defpackage;

import java.util.Locale;
public final class w49 implements kx7, mx7 {
    public final byte a;
    public final c59 b;

    public w49(c59 c59Var, byte b) {
        this.a = b;
        this.b = c59Var;
    }

    @Override
    public final String d(int i) {
        byte b = this.a;
        c59 c59Var = this.b;
        switch (b) {
            case 0:
                if (c59Var.P) {
                    return jh6.a0("MilesShort", null, 2131748154, Integer.valueOf(i));
                }
                return jh6.a0("KMetersShort", null, 2131748791, Integer.valueOf(i));
            default:
                if (c59Var.P) {
                    if (i == 1) {
                        return jh6.a0("FootsShort", null, 2131750555, 250);
                    }
                    if (i > 1) {
                        i--;
                    }
                    Locale locale = Locale.US;
                    return gp9.k(i, ".");
                } else if (i == 1) {
                    return jh6.a0("MetersShort", null, 2131748169, 50);
                } else {
                    if (i > 1) {
                        i--;
                    }
                    return jh6.a0("MetersShort", null, 2131748169, Integer.valueOf(i * 100));
                }
        }
    }

    @Override
    public final void i(ox7 ox7Var, int i) {
        c59 c59Var = this.b;
        try {
            c59Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        c59Var.c(true);
    }
}
