package defpackage;

import java.util.Locale;
public final class y59 implements hy7, jy7 {
    public final byte a;
    public final d69 b;

    public y59(d69 d69Var, byte b) {
        this.a = b;
        this.b = d69Var;
    }

    @Override
    public final String c(int i) {
        byte b = this.a;
        d69 d69Var = this.b;
        switch (b) {
            case 0:
                if (d69Var.P) {
                    return fi6.a0("MilesShort", null, 2131748138, Integer.valueOf(i));
                }
                return fi6.a0("KMetersShort", null, 2131748782, Integer.valueOf(i));
            default:
                if (d69Var.P) {
                    if (i == 1) {
                        return fi6.a0("FootsShort", null, 2131750555, 250);
                    }
                    if (i > 1) {
                        i--;
                    }
                    Locale locale = Locale.US;
                    return ms9.j(i, ".");
                } else if (i == 1) {
                    return fi6.a0("MetersShort", null, 2131748153, 50);
                } else {
                    if (i > 1) {
                        i--;
                    }
                    return fi6.a0("MetersShort", null, 2131748153, Integer.valueOf(i * 100));
                }
        }
    }

    @Override
    public final void k(ly7 ly7Var, int i) {
        d69 d69Var = this.b;
        try {
            d69Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        d69Var.c(true);
    }
}
