package defpackage;

import org.telegram.tgnet.TLRPC;
public final class yt1 extends bi8 {
    public final u87 a;
    public final ms6 b;
    public final cw1 c;

    public yt1(cw1 cw1Var, u87 u87Var, ms6 ms6Var) {
        this.c = cw1Var;
        this.a = u87Var;
        this.b = ms6Var;
    }

    @Override
    public final void L(int i, pkc pkcVar, boolean z, int i2, int i3, boolean z2) {
        cw1 cw1Var = this.c;
        if (cw1Var.H5 != this.a) {
            return;
        }
        ms6 ms6Var = this.b;
        if (!ms6Var.w && !ms6Var.v && !ms6Var.u && pkcVar == null) {
            cw1Var.a0.v0();
        } else {
            cw1Var.I(ms6Var, pkcVar, z, i2, z2, 0L);
        }
    }

    @Override
    public final ii8 M(u87 u87Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        return this.c.c7(this.a, null, i, z, true);
    }

    @Override
    public final boolean P() {
        cw1 cw1Var = this.c;
        if (cw1Var.a0 != null && cw1Var.X7()) {
            cw1Var.a0.V();
            return true;
        }
        return false;
    }

    @Override
    public final u87 V() {
        u87 u87Var = this.c.H5;
        u87 u87Var2 = this.a;
        if (u87Var == u87Var2) {
            return u87Var2;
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
