package defpackage;

import java.util.ArrayList;
public final class xx9 extends k4c {
    public final iy9 F0;
    public final ky9 G0;

    public xx9(ky9 ky9Var, iy9 iy9Var) {
        this.G0 = ky9Var;
        this.F0 = iy9Var;
    }

    @Override
    public final boolean B() {
        ky9 ky9Var = this.G0;
        CharSequence q = ky9Var.z3.q();
        if (q != null && q.length() != 0) {
            ky9Var.m5(q);
            return true;
        }
        return true;
    }

    @Override
    public final void C() {
        ky9 ky9Var = this.G0;
        CharSequence q = ky9Var.z3.q();
        if (q != null && q.length() > 0) {
            ky9Var.m5(q);
        }
        ky9Var.H2();
    }

    @Override
    public final void E() {
        super.E();
        this.F0.n();
    }

    @Override
    public final void G() {
        this.G0.j4();
    }

    @Override
    public final boolean I() {
        if (Z()) {
            return true;
        }
        return this.G0.c5();
    }

    @Override
    public final void J(float f, float f2) {
        ky9 ky9Var = this.G0;
        ky9Var.E3 = true;
        ky9Var.F3 = f;
        ky9Var.G3 = f2;
    }

    @Override
    public final boolean i() {
        int size;
        String str;
        int length;
        ky9 ky9Var = this.G0;
        xx9 xx9Var = ky9Var.z3;
        ArrayList arrayList = ky9Var.x3;
        boolean z = false;
        if (!arrayList.isEmpty() && xx9Var.w() && xx9Var.p0 == 0 && xx9Var.q0 == 0 && xx9Var.r0 <= 0 && xx9Var.s0 == (size = arrayList.size() - 1)) {
            mm0 mm0Var = (mm0) arrayList.get(size);
            if (g2a.n(mm0Var.b)) {
                str = i2a.l(g2a.h(mm0Var.b));
            } else {
                str = "";
            }
            int i = !str.isEmpty();
            if (xx9Var.t0 == i) {
                if (i == 1) {
                    length = str.length();
                } else {
                    length = g2a.y(mm0Var.b).length();
                }
                if (xx9Var.u0 >= length) {
                    z = true;
                }
            }
        }
        return !z;
    }

    @Override
    public final int n() {
        return this.G0.getPaddingBottom();
    }

    @Override
    public final int o() {
        return this.G0.getPaddingTop();
    }
}
