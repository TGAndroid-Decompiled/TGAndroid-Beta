package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class xy9 extends c79 {
    public final yy9 g0;

    public xy9(yy9 yy9Var, int i, View view, TLRPC.TL_reactionCount tL_reactionCount, kqb kqbVar) {
        super(null, i, view, tL_reactionCount, true, kqbVar);
        this.g0 = yy9Var;
    }

    @Override
    public final boolean e() {
        if (this.v <= 0 && !this.t && this.E.l == 1.0f) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean h() {
        return !e();
    }

    @Override
    public final int i() {
        return 18;
    }

    @Override
    public final void r(float f) {
        int i;
        int i2;
        int v0;
        int i3 = this.h;
        yy9 yy9Var = this.g0;
        boolean z = yy9Var.e;
        zy9 zy9Var = yy9Var.s;
        if (z) {
            i = pqb.wk;
        } else {
            i = pqb.mb;
        }
        this.M = en2.f(f, i3, pqb.v0(i, zy9Var.c));
        int i4 = this.f;
        if (yy9Var.e) {
            i2 = pqb.v0(pqb.tk, zy9Var.c);
        } else {
            i2 = 0;
        }
        int f2 = en2.f(f, i4, i2);
        this.N = f2;
        this.M = pqb.v(f2, this.M);
        int i5 = this.g;
        if (yy9Var.e) {
            v0 = 1526726655;
        } else {
            v0 = pqb.v0(pqb.nb, zy9Var.c);
        }
        this.O = en2.f(f, i5, v0);
    }
}
