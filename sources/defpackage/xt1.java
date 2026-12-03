package defpackage;

import org.telegram.tgnet.TLRPC;
public final class xt1 extends ai8 {
    public final s87 a;
    public final ks6 b;
    public final bw1 c;

    public xt1(bw1 bw1Var, s87 s87Var, ks6 ks6Var) {
        this.c = bw1Var;
        this.a = s87Var;
        this.b = ks6Var;
    }

    @Override
    public final void L(int i, okc okcVar, boolean z, int i2, int i3, boolean z2) {
        bw1 bw1Var = this.c;
        if (bw1Var.H5 != this.a) {
            return;
        }
        ks6 ks6Var = this.b;
        if (!ks6Var.w && !ks6Var.v && !ks6Var.u && okcVar == null) {
            bw1Var.a0.w0();
        } else {
            bw1Var.I(ks6Var, okcVar, z, i2, z2, 0L);
        }
    }

    @Override
    public final hi8 M(s87 s87Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        return this.c.c7(this.a, null, i, z, true);
    }

    @Override
    public final boolean P() {
        bw1 bw1Var = this.c;
        if (bw1Var.a0 != null && bw1Var.X7()) {
            bw1Var.a0.V();
            return true;
        }
        return false;
    }

    @Override
    public final s87 V() {
        s87 s87Var = this.c.H5;
        s87 s87Var2 = this.a;
        if (s87Var == s87Var2) {
            return s87Var2;
        }
        return null;
    }

    @Override
    public final void f(CharSequence charSequence) {
        this.c.a0.Q1(charSequence, false);
    }

    @Override
    public final boolean h() {
        return false;
    }
}
