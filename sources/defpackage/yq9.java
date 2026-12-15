package defpackage;

import java.util.ArrayList;
public final class yq9 extends hwb {
    public final ir9 F0;
    public final kr9 G0;

    public yq9(kr9 kr9Var, ir9 ir9Var) {
        this.G0 = kr9Var;
        this.F0 = ir9Var;
    }

    @Override
    public final boolean B() {
        kr9 kr9Var = this.G0;
        CharSequence q = kr9Var.w3.q();
        if (q != null && q.length() != 0) {
            kr9Var.m5(q);
            return true;
        }
        return true;
    }

    @Override
    public final void C() {
        kr9 kr9Var = this.G0;
        CharSequence q = kr9Var.w3.q();
        if (q != null && q.length() > 0) {
            kr9Var.m5(q);
        }
        kr9Var.H2();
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
        kr9 kr9Var = this.G0;
        kr9Var.B3 = true;
        kr9Var.C3 = f;
        kr9Var.D3 = f2;
    }

    @Override
    public final boolean i() {
        int size;
        String str;
        int length;
        kr9 kr9Var = this.G0;
        yq9 yq9Var = kr9Var.w3;
        ArrayList arrayList = kr9Var.u3;
        boolean z = false;
        if (!arrayList.isEmpty() && yq9Var.w() && yq9Var.p0 == 0 && yq9Var.q0 == 0 && yq9Var.r0 <= 0 && yq9Var.s0 == (size = arrayList.size() - 1)) {
            wl0 wl0Var = (wl0) arrayList.get(size);
            if (gv9.n(wl0Var.b)) {
                str = iv9.l(gv9.h(wl0Var.b));
            } else {
                str = "";
            }
            int i = !str.isEmpty();
            if (yq9Var.t0 == i) {
                if (i == 1) {
                    length = str.length();
                } else {
                    length = gv9.y(wl0Var.b).length();
                }
                if (yq9Var.u0 >= length) {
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
