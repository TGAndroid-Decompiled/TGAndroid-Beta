package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class y1a extends da9 {
    public final z1a g0;

    public y1a(z1a z1aVar, int i, View view, TLRPC.TL_reactionCount tL_reactionCount, stb stbVar) {
        super(null, i, view, tL_reactionCount, true, stbVar);
        this.g0 = z1aVar;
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
        z1a z1aVar = this.g0;
        boolean z = z1aVar.e;
        a2a a2aVar = z1aVar.s;
        if (z) {
            i = xtb.wk;
        } else {
            i = xtb.mb;
        }
        this.M = lo2.f(f, i3, xtb.v0(i, a2aVar.c));
        int i4 = this.f;
        if (z1aVar.e) {
            i2 = xtb.v0(xtb.tk, a2aVar.c);
        } else {
            i2 = 0;
        }
        int f2 = lo2.f(f, i4, i2);
        this.N = f2;
        this.M = xtb.v(f2, this.M);
        int i5 = this.g;
        if (z1aVar.e) {
            v0 = 1526726655;
        } else {
            v0 = xtb.v0(xtb.nb, a2aVar.c);
        }
        this.O = lo2.f(f, i5, v0);
    }
}
