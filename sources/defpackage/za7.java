package defpackage;
public final class za7 implements kb7 {
    public final byte a;
    public final lb7 b;
    public final int c;

    public za7(lb7 lb7Var, int i, byte b) {
        this.a = b;
        this.b = lb7Var;
        this.c = i;
    }

    @Override
    public final void a(s97 s97Var) {
        byte b = this.a;
        int i = 0;
        r0 = false;
        boolean z = false;
        i = 0;
        i = 0;
        int i2 = this.c;
        lb7 lb7Var = this.b;
        switch (b) {
            case 0:
                ta7 ta7Var = lb7Var.j;
                ta7Var.t();
                pw8 pw8Var = ta7Var.t;
                int i3 = pf6.a;
                if (i2 != -1 && i2 != 0) {
                    if (i2 != 1) {
                        if (i2 != 2 && i2 != 3) {
                            b2e.g("LegacyConversions", "Unrecognized PlaybackStateCompat.RepeatMode: " + i2 + " was converted to `Player.REPEAT_MODE_OFF`");
                        } else {
                            i = 2;
                        }
                    } else {
                        i = 1;
                    }
                }
                pw8Var.n0(i);
                return;
            default:
                ta7 ta7Var2 = lb7Var.j;
                ta7Var2.t();
                pw8 pw8Var2 = ta7Var2.t;
                int i4 = pf6.a;
                if (i2 != -1 && i2 != 0) {
                    if (i2 != 1 && i2 != 2) {
                        to6.k(bxb.i(i2, "Unrecognized ShuffleMode: "));
                        return;
                    }
                    z = true;
                }
                pw8Var2.v(z);
                return;
        }
    }
}
