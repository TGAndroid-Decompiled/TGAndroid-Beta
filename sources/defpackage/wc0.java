package defpackage;
public final class wc0 implements te, qm2 {
    public final byte a;
    public final ld0 b;

    public wc0(ld0 ld0Var, byte b) {
        this.a = b;
        this.b = ld0Var;
    }

    @Override
    public final int h0(int i) {
        return 0;
    }

    @Override
    public final void q(bf bfVar, int i) {
        byte b = this.a;
        ld0 ld0Var = this.b;
        switch (b) {
            case 0:
                ld0Var.finishFragment();
                return;
            default:
                ld0Var.finishFragment();
                return;
        }
    }

    @Override
    public final void v(int i, int i2, boolean z) {
        ld0 ld0Var = this.b;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 == 3) {
                        gd0 gd0Var = ld0Var.h0;
                        int i3 = gd0Var.f;
                        if (i3 != i && (i3 == 0 || i == 0)) {
                            gd0 a = gd0Var.a();
                            ld0Var.h0 = a;
                            ld0Var.a.b(a, true);
                            ld0Var.A0();
                        }
                        ld0Var.h0.f = i;
                    }
                } else {
                    gd0 gd0Var2 = ld0Var.h0;
                    int i4 = gd0Var2.e;
                    if (i4 != i && (i4 == 0 || i == 0)) {
                        gd0 a2 = gd0Var2.a();
                        ld0Var.h0 = a2;
                        ld0Var.a.b(a2, true);
                        ld0Var.A0();
                    }
                    ld0Var.h0.e = i;
                }
            } else {
                gd0 gd0Var3 = ld0Var.h0;
                int i5 = gd0Var3.d;
                if (i5 != i && (i5 == 0 || i == 0)) {
                    gd0 a3 = gd0Var3.a();
                    ld0Var.h0 = a3;
                    ld0Var.a.b(a3, true);
                    ld0Var.A0();
                }
                ld0Var.h0.d = i;
            }
        } else {
            gd0 gd0Var4 = ld0Var.h0;
            int i6 = gd0Var4.c;
            if (i6 != i && (i6 == 0 || i == 0)) {
                gd0 a4 = gd0Var4.a();
                ld0Var.h0 = a4;
                ld0Var.a.b(a4, true);
                ld0Var.A0();
            }
            ld0Var.h0.c = i;
        }
        ws7.e().k(ws7.A4, new Object[0]);
        ld0Var.a.invalidate();
    }

    @Override
    public final void g() {
    }

    @Override
    public final void f(boolean z) {
    }
}
