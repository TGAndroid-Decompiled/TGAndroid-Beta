package defpackage;

import org.telegram.tgnet.TLRPC;
public final class wt1 extends kn8 {
    public final fc7 a;
    public final xv6 b;
    public final zv1 c;

    public wt1(zv1 zv1Var, fc7 fc7Var, xv6 xv6Var) {
        this.c = zv1Var;
        this.a = fc7Var;
        this.b = xv6Var;
    }

    @Override
    public final void L(int i, fsc fscVar, boolean z, int i2, int i3, boolean z2) {
        zv1 zv1Var = this.c;
        if (zv1Var.I5 != this.a) {
            return;
        }
        xv6 xv6Var = this.b;
        if (!xv6Var.w && !xv6Var.v && !xv6Var.u && fscVar == null) {
            zv1Var.b0.w0();
        } else {
            zv1Var.G(xv6Var, fscVar, z, i2, z2, 0L);
        }
    }

    @Override
    public final rn8 M(fc7 fc7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        return this.c.b7(this.a, null, i, z, true);
    }

    @Override
    public final boolean P() {
        zv1 zv1Var = this.c;
        if (zv1Var.b0 != null && zv1Var.V7()) {
            zv1Var.b0.V();
            return true;
        }
        return false;
    }

    @Override
    public final fc7 V() {
        fc7 fc7Var = this.c.I5;
        fc7 fc7Var2 = this.a;
        if (fc7Var == fc7Var2) {
            return fc7Var2;
        }
        return null;
    }

    @Override
    public final void f(CharSequence charSequence) {
        this.c.b0.Q1(charSequence, false);
    }

    @Override
    public final boolean h() {
        return false;
    }
}
