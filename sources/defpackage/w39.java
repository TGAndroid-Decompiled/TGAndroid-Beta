package defpackage;

import java.util.Locale;
public final class w39 implements sw7, uw7 {
    public final byte a;
    public final c49 b;

    public w39(c49 c49Var, byte b) {
        this.a = b;
        this.b = c49Var;
    }

    @Override
    public final String d(int i) {
        byte b = this.a;
        c49 c49Var = this.b;
        switch (b) {
            case 0:
                if (c49Var.P) {
                    return fg6.a0("MilesShort", null, 2131748171, Integer.valueOf(i));
                }
                return fg6.a0("KMetersShort", null, 2131748808, Integer.valueOf(i));
            default:
                if (c49Var.P) {
                    if (i == 1) {
                        return fg6.a0("FootsShort", null, 2131750554, 250);
                    }
                    if (i > 1) {
                        i--;
                    }
                    Locale locale = Locale.US;
                    return to9.k(i, ".");
                } else if (i == 1) {
                    return fg6.a0("MetersShort", null, 2131748186, 50);
                } else {
                    if (i > 1) {
                        i--;
                    }
                    return fg6.a0("MetersShort", null, 2131748186, Integer.valueOf(i * 100));
                }
        }
    }

    @Override
    public final void h(ww7 ww7Var, int i) {
        c49 c49Var = this.b;
        try {
            c49Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        c49Var.c(true);
    }
}
