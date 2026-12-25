package defpackage;

import java.util.ArrayList;
public final class xp5 implements vca {
    public final yp5 a;

    public xp5(yp5 yp5Var) {
        this.a = yp5Var;
    }

    @Override
    public final jv6 G0() {
        return null;
    }

    @Override
    public final boolean h1(int i) {
        return true;
    }

    @Override
    public final void l(int i) {
        yp5 yp5Var = this.a;
        zp5 zp5Var = yp5Var.x;
        if (i >= 0 && i == yp5Var.n && !yp5Var.h) {
            boolean z = true;
            int i2 = yp5Var.f - 1;
            if (zp5Var.s1.getVisibility() != 0) {
                z = false;
            }
            yp5Var.f();
            if (yp5Var.f > i2) {
                zp5Var.F0(i2);
            }
            if (!yp5Var.d.e() && zp5Var.m1.Z0()) {
                zp5Var.s1.e(false, z);
            }
        }
    }

    @Override
    public final jv6 t0() {
        return this.a.x.X1;
    }

    @Override
    public final void k1(ArrayList arrayList) {
    }
}
