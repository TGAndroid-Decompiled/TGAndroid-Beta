package defpackage;

import org.telegram.tgnet.TLRPC;
public final class ys1 extends gg8 {
    public final a77 a;
    public final uq6 b;
    public final cv1 c;

    public ys1(cv1 cv1Var, a77 a77Var, uq6 uq6Var) {
        this.c = cv1Var;
        this.a = a77Var;
        this.b = uq6Var;
    }

    @Override
    public final void L(int i, nic nicVar, boolean z, int i2, int i3, boolean z2) {
        cv1 cv1Var = this.c;
        if (cv1Var.H5 != this.a) {
            return;
        }
        uq6 uq6Var = this.b;
        if (!uq6Var.w && !uq6Var.v && !uq6Var.u && nicVar == null) {
            cv1Var.a0.w0();
        } else {
            cv1Var.F(uq6Var, nicVar, z, i2, z2, 0L);
        }
    }

    @Override
    public final ng8 M(a77 a77Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        return this.c.b7(this.a, null, i, z, true);
    }

    @Override
    public final boolean P() {
        cv1 cv1Var = this.c;
        if (cv1Var.a0 != null && cv1Var.W7()) {
            cv1Var.a0.U();
            return true;
        }
        return false;
    }

    @Override
    public final a77 V() {
        a77 a77Var = this.c.H5;
        a77 a77Var2 = this.a;
        if (a77Var == a77Var2) {
            return a77Var2;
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
