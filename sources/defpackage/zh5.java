package defpackage;

import java.util.ArrayList;
public final class zh5 implements t2a {
    public final ai5 a;

    public zh5(ai5 ai5Var) {
        this.a = ai5Var;
    }

    @Override
    public final qm6 C0() {
        return this.a.x.U1;
    }

    @Override
    public final qm6 V0() {
        return null;
    }

    @Override
    public final void p(int i) {
        ai5 ai5Var = this.a;
        bi5 bi5Var = ai5Var.x;
        if (i >= 0 && i == ai5Var.n && !ai5Var.h) {
            boolean z = true;
            int i2 = ai5Var.f - 1;
            if (bi5Var.p1.getVisibility() != 0) {
                z = false;
            }
            ai5Var.f();
            if (ai5Var.f > i2) {
                bi5Var.E0(i2);
            }
            if (!ai5Var.d.e() && bi5Var.j1.X0()) {
                bi5Var.p1.e(false, z);
            }
        }
    }

    @Override
    public final boolean s1(int i) {
        return true;
    }

    @Override
    public final void W1(ArrayList arrayList) {
    }
}
