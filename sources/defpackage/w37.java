package defpackage;
public final class w37 implements h47 {
    public final byte a;
    public final i47 b;
    public final int c;

    public w37(i47 i47Var, int i, byte b) {
        this.a = b;
        this.b = i47Var;
        this.c = i;
    }

    @Override
    public final void a(p27 p27Var) {
        byte b = this.a;
        int i = 0;
        r0 = false;
        boolean z = false;
        i = 0;
        i = 0;
        int i2 = this.c;
        i47 i47Var = this.b;
        switch (b) {
            case 0:
                q37 q37Var = i47Var.j;
                q37Var.t();
                po8 po8Var = q37Var.t;
                int i3 = g86.a;
                if (i2 != -1 && i2 != 0) {
                    if (i2 != 1) {
                        if (i2 != 2 && i2 != 3) {
                            ood.f("LegacyConversions", "Unrecognized PlaybackStateCompat.RepeatMode: " + i2 + " was converted to `Player.REPEAT_MODE_OFF`");
                        } else {
                            i = 2;
                        }
                    } else {
                        i = 1;
                    }
                }
                po8Var.n0(i);
                return;
            default:
                q37 q37Var2 = i47Var.j;
                q37Var2.t();
                po8 po8Var2 = q37Var2.t;
                int i4 = g86.a;
                if (i2 != -1 && i2 != 0) {
                    if (i2 != 1 && i2 != 2) {
                        jh6.j(op9.k(i2, "Unrecognized ShuffleMode: "));
                        return;
                    }
                    z = true;
                }
                po8Var2.v(z);
                return;
        }
    }
}
