package defpackage;

import org.telegram.tgnet.TLRPC;
public final class xt1 extends hl8 {
    public final xa7 a;
    public final uu6 b;
    public final yv1 c;

    public xt1(yv1 yv1Var, xa7 xa7Var, uu6 uu6Var) {
        this.c = yv1Var;
        this.a = xa7Var;
        this.b = uu6Var;
    }

    @Override
    public final void L(int i, daf dafVar, boolean z, int i2, int i3, boolean z2) {
        yv1 yv1Var = this.c;
        if (yv1Var.M5 != this.a) {
            return;
        }
        uu6 uu6Var = this.b;
        if (!uu6Var.w && !uu6Var.v && !uu6Var.u && dafVar == null) {
            yv1Var.e0.x0();
        } else {
            yv1Var.M(uu6Var, dafVar, z, i2, z2, 0L);
        }
    }

    @Override
    public final ol8 M(xa7 xa7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        return this.c.m7(this.a, null, i, z, true);
    }

    @Override
    public final boolean P() {
        yv1 yv1Var = this.c;
        if (yv1Var.e0 != null && yv1Var.g8()) {
            yv1Var.e0.W();
            return true;
        }
        return false;
    }

    @Override
    public final xa7 V() {
        xa7 xa7Var = this.c.M5;
        xa7 xa7Var2 = this.a;
        if (xa7Var == xa7Var2) {
            return xa7Var2;
        }
        return null;
    }

    @Override
    public final void f(CharSequence charSequence) {
        this.c.e0.W1(charSequence, false);
    }

    @Override
    public final boolean h() {
        return false;
    }
}
