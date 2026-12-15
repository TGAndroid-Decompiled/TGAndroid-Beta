package defpackage;

import java.util.ArrayList;
public final class zj5 implements o4a {
    public final ak5 a;

    public zj5(ak5 ak5Var) {
        this.a = ak5Var;
    }

    @Override
    public final to6 S0() {
        return this.a.x.U1;
    }

    @Override
    public final boolean T1(int i) {
        return true;
    }

    @Override
    public final void s(int i) {
        ak5 ak5Var = this.a;
        bk5 bk5Var = ak5Var.x;
        if (i >= 0 && i == ak5Var.n && !ak5Var.h) {
            boolean z = true;
            int i2 = ak5Var.f - 1;
            if (bk5Var.p1.getVisibility() != 0) {
                z = false;
            }
            ak5Var.f();
            if (ak5Var.f > i2) {
                bk5Var.E0(i2);
            }
            if (!ak5Var.d.e() && bk5Var.j1.Y0()) {
                bk5Var.p1.e(false, z);
            }
        }
    }

    @Override
    public final to6 u1() {
        return null;
    }

    @Override
    public final void l2(ArrayList arrayList) {
    }
}
