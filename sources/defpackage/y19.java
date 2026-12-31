package defpackage;

import java.util.Locale;
public final class y19 implements rv7, tv7 {
    public final byte a;
    public final a29 b;

    public y19(a29 a29Var, byte b) {
        this.a = b;
        this.b = a29Var;
    }

    @Override
    public final String b(int i) {
        byte b = this.a;
        a29 a29Var = this.b;
        switch (b) {
            case 0:
                if (a29Var.S) {
                    return rf6.a0("MilesShort", null, 2131748028, Integer.valueOf(i));
                }
                return rf6.a0("KMetersShort", null, 2131748703, Integer.valueOf(i));
            default:
                if (a29Var.S) {
                    if (i == 1) {
                        return rf6.a0("FootsShort", null, 2131750519, 250);
                    }
                    if (i > 1) {
                        i--;
                    }
                    Locale locale = Locale.US;
                    return loa.k(i, ".");
                } else if (i == 1) {
                    return rf6.a0("MetersShort", null, 2131748043, 50);
                } else {
                    if (i > 1) {
                        i--;
                    }
                    return rf6.a0("MetersShort", null, 2131748043, Integer.valueOf(i * 100));
                }
        }
    }

    @Override
    public final void f(vv7 vv7Var, int i) {
        a29 a29Var = this.b;
        try {
            a29Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        a29Var.c(true);
    }
}
