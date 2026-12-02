package defpackage;

import org.telegram.tgnet.TLRPC;
public final class xt1 extends bi8 {
    public final t87 a;
    public final ls6 b;
    public final bw1 c;

    public xt1(bw1 bw1Var, t87 t87Var, ls6 ls6Var) {
        this.c = bw1Var;
        this.a = t87Var;
        this.b = ls6Var;
    }

    @Override
    public final void L(int i, pkc pkcVar, boolean z, int i2, int i3, boolean z2) {
        bw1 bw1Var = this.c;
        if (bw1Var.H5 != this.a) {
            return;
        }
        ls6 ls6Var = this.b;
        if (!ls6Var.w && !ls6Var.v && !ls6Var.u && pkcVar == null) {
            bw1Var.a0.w0();
        } else {
            bw1Var.I(ls6Var, pkcVar, z, i2, z2, 0L);
        }
    }

    @Override
    public final ii8 M(t87 t87Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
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
    public final t87 V() {
        t87 t87Var = this.c.H5;
        t87 t87Var2 = this.a;
        if (t87Var == t87Var2) {
            return t87Var2;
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
