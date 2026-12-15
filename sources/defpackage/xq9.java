package defpackage;

import java.util.ArrayList;
public final class xq9 extends fwb {
    public final hr9 F0;
    public final jr9 G0;

    public xq9(jr9 jr9Var, hr9 hr9Var) {
        this.G0 = jr9Var;
        this.F0 = hr9Var;
    }

    @Override
    public final boolean B() {
        jr9 jr9Var = this.G0;
        CharSequence q = jr9Var.w3.q();
        if (q != null && q.length() != 0) {
            jr9Var.m5(q);
            return true;
        }
        return true;
    }

    @Override
    public final void C() {
        jr9 jr9Var = this.G0;
        CharSequence q = jr9Var.w3.q();
        if (q != null && q.length() > 0) {
            jr9Var.m5(q);
        }
        jr9Var.H2();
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
        jr9 jr9Var = this.G0;
        jr9Var.B3 = true;
        jr9Var.C3 = f;
        jr9Var.D3 = f2;
    }

    @Override
    public final boolean i() {
        int size;
        String str;
        int length;
        jr9 jr9Var = this.G0;
        xq9 xq9Var = jr9Var.w3;
        ArrayList arrayList = jr9Var.u3;
        boolean z = false;
        if (!arrayList.isEmpty() && xq9Var.w() && xq9Var.p0 == 0 && xq9Var.q0 == 0 && xq9Var.r0 <= 0 && xq9Var.s0 == (size = arrayList.size() - 1)) {
            wl0 wl0Var = (wl0) arrayList.get(size);
            if (fv9.n(wl0Var.b)) {
                str = hv9.l(fv9.h(wl0Var.b));
            } else {
                str = "";
            }
            int i = !str.isEmpty();
            if (xq9Var.t0 == i) {
                if (i == 1) {
                    length = str.length();
                } else {
                    length = fv9.y(wl0Var.b).length();
                }
                if (xq9Var.u0 >= length) {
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
