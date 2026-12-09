package defpackage;

import java.util.ArrayList;
public final class xp9 extends pub {
    public final hq9 F0;
    public final jq9 G0;

    public xp9(jq9 jq9Var, hq9 hq9Var) {
        this.G0 = jq9Var;
        this.F0 = hq9Var;
    }

    @Override
    public final boolean B() {
        jq9 jq9Var = this.G0;
        CharSequence q = jq9Var.w3.q();
        if (q != null && q.length() != 0) {
            jq9Var.m5(q);
            return true;
        }
        return true;
    }

    @Override
    public final void C() {
        jq9 jq9Var = this.G0;
        CharSequence q = jq9Var.w3.q();
        if (q != null && q.length() > 0) {
            jq9Var.m5(q);
        }
        jq9Var.H2();
    }

    @Override
    public final void E() {
        super.E();
        this.F0.g();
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
        jq9 jq9Var = this.G0;
        jq9Var.B3 = true;
        jq9Var.C3 = f;
        jq9Var.D3 = f2;
    }

    @Override
    public final boolean i() {
        int size;
        String str;
        int length;
        jq9 jq9Var = this.G0;
        xp9 xp9Var = jq9Var.w3;
        ArrayList arrayList = jq9Var.u3;
        boolean z = false;
        if (!arrayList.isEmpty() && xp9Var.w() && xp9Var.p0 == 0 && xp9Var.q0 == 0 && xp9Var.r0 <= 0 && xp9Var.s0 == (size = arrayList.size() - 1)) {
            vl0 vl0Var = (vl0) arrayList.get(size);
            if (fu9.n(vl0Var.b)) {
                str = hu9.l(fu9.h(vl0Var.b));
            } else {
                str = "";
            }
            int i = !str.isEmpty();
            if (xp9Var.t0 == i) {
                if (i == 1) {
                    length = str.length();
                } else {
                    length = fu9.y(vl0Var.b).length();
                }
                if (xp9Var.u0 >= length) {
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
