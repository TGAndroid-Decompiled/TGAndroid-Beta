package defpackage;

import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class x1a extends ca9 {
    public final y1a g0;

    public x1a(y1a y1aVar, int i, View view, TLRPC.TL_reactionCount tL_reactionCount, rtb rtbVar) {
        super(null, i, view, tL_reactionCount, true, rtbVar);
        this.g0 = y1aVar;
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
        y1a y1aVar = this.g0;
        boolean z = y1aVar.e;
        z1a z1aVar = y1aVar.s;
        if (z) {
            i = wtb.wk;
        } else {
            i = wtb.mb;
        }
        this.M = lo2.f(f, i3, wtb.v0(i, z1aVar.c));
        int i4 = this.f;
        if (y1aVar.e) {
            i2 = wtb.v0(wtb.tk, z1aVar.c);
        } else {
            i2 = 0;
        }
        int f2 = lo2.f(f, i4, i2);
        this.N = f2;
        this.M = wtb.v(f2, this.M);
        int i5 = this.g;
        if (y1aVar.e) {
            v0 = 1526726655;
        } else {
            v0 = wtb.v0(wtb.nb, z1aVar.c);
        }
        this.O = lo2.f(f, i5, v0);
    }
}
