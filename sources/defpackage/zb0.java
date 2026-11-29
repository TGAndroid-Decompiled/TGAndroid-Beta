package defpackage;
public final class zb0 implements fe, on2 {
    public final byte a;
    public final oc0 b;

    public zb0(oc0 oc0Var, byte b) {
        this.a = b;
        this.b = oc0Var;
    }

    @Override
    public final void c(int i, int i2, boolean z) {
        oc0 oc0Var = this.b;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 == 3) {
                        jc0 jc0Var = oc0Var.Z;
                        int i3 = jc0Var.f;
                        if (i3 != i && (i3 == 0 || i == 0)) {
                            jc0 a = jc0Var.a();
                            oc0Var.Z = a;
                            oc0Var.a.b(a, true);
                            oc0Var.s0();
                        }
                        oc0Var.Z.f = i;
                    }
                } else {
                    jc0 jc0Var2 = oc0Var.Z;
                    int i4 = jc0Var2.e;
                    if (i4 != i && (i4 == 0 || i == 0)) {
                        jc0 a2 = jc0Var2.a();
                        oc0Var.Z = a2;
                        oc0Var.a.b(a2, true);
                        oc0Var.s0();
                    }
                    oc0Var.Z.e = i;
                }
            } else {
                jc0 jc0Var3 = oc0Var.Z;
                int i5 = jc0Var3.d;
                if (i5 != i && (i5 == 0 || i == 0)) {
                    jc0 a3 = jc0Var3.a();
                    oc0Var.Z = a3;
                    oc0Var.a.b(a3, true);
                    oc0Var.s0();
                }
                oc0Var.Z.d = i;
            }
        } else {
            jc0 jc0Var4 = oc0Var.Z;
            int i6 = jc0Var4.c;
            if (i6 != i && (i6 == 0 || i == 0)) {
                jc0 a4 = jc0Var4.a();
                oc0Var.Z = a4;
                oc0Var.a.b(a4, true);
                oc0Var.s0();
            }
            oc0Var.Z.c = i;
        }
        op7.e().k(op7.u4, new Object[0]);
        oc0Var.a.invalidate();
    }

    @Override
    public final int d(int i) {
        return 0;
    }

    @Override
    public final void v(ie ieVar, int i) {
        byte b = this.a;
        oc0 oc0Var = this.b;
        switch (b) {
            case 0:
                oc0Var.finishFragment();
                return;
            default:
                oc0Var.finishFragment();
                return;
        }
    }

    @Override
    public final void b() {
    }

    @Override
    public final void a(boolean z) {
    }
}
