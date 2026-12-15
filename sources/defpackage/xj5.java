package defpackage;

import java.util.ArrayList;
public final class xj5 implements l4a {
    public final yj5 a;

    public xj5(yj5 yj5Var) {
        this.a = yj5Var;
    }

    @Override
    public final ro6 S0() {
        return this.a.x.U1;
    }

    @Override
    public final boolean T1(int i) {
        return true;
    }

    @Override
    public final void s(int i) {
        yj5 yj5Var = this.a;
        zj5 zj5Var = yj5Var.x;
        if (i >= 0 && i == yj5Var.n && !yj5Var.h) {
            boolean z = true;
            int i2 = yj5Var.f - 1;
            if (zj5Var.p1.getVisibility() != 0) {
                z = false;
            }
            yj5Var.f();
            if (yj5Var.f > i2) {
                zj5Var.E0(i2);
            }
            if (!yj5Var.d.e() && zj5Var.j1.Y0()) {
                zj5Var.p1.e(false, z);
            }
        }
    }

    @Override
    public final ro6 u1() {
        return null;
    }

    @Override
    public final void l2(ArrayList arrayList) {
    }
}
