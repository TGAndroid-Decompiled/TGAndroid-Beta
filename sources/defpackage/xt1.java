package defpackage;

import org.telegram.tgnet.TLRPC;
public final class xt1 extends ij8 {
    public final e97 a;
    public final ws6 b;
    public final bw1 c;

    public xt1(bw1 bw1Var, e97 e97Var, ws6 ws6Var) {
        this.c = bw1Var;
        this.a = e97Var;
        this.b = ws6Var;
    }

    @Override
    public final void L(int i, emc emcVar, boolean z, int i2, int i3, boolean z2) {
        bw1 bw1Var = this.c;
        if (bw1Var.H5 != this.a) {
            return;
        }
        ws6 ws6Var = this.b;
        if (!ws6Var.w && !ws6Var.v && !ws6Var.u && emcVar == null) {
            bw1Var.a0.v0();
        } else {
            bw1Var.H(ws6Var, emcVar, z, i2, z2, 0L);
        }
    }

    @Override
    public final pj8 M(e97 e97Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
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
    public final e97 V() {
        e97 e97Var = this.c.H5;
        e97 e97Var2 = this.a;
        if (e97Var == e97Var2) {
            return e97Var2;
        }
        return null;
    }

    @Override
    public final void f(CharSequence charSequence) {
        this.c.a0.P1(charSequence, false);
    }

    @Override
    public final boolean h() {
        return false;
    }
}
