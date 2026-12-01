package defpackage;
public final class wac {
    public final fbc a;
    public final ibc b;

    public wac(ibc ibcVar, fbc fbcVar) {
        this.b = ibcVar;
        this.a = fbcVar;
    }

    public final int a() {
        return this.b.s.w;
    }

    public final void b(boolean z) {
        ibc ibcVar = this.b;
        yac yacVar = ibcVar.n;
        if (z) {
            cc9 adapter = yacVar.getAdapter();
            bab babVar = ibcVar.w;
            if (adapter != babVar) {
                yacVar.setAdapter(babVar);
            } else {
                return;
            }
        } else {
            cc9 adapter2 = yacVar.getAdapter();
            hbc hbcVar = ibcVar.s;
            if (adapter2 != hbcVar) {
                yacVar.setAdapter(hbcVar);
            } else {
                return;
            }
        }
        if (yacVar.getAdapter().b() > 0) {
            ibcVar.r.h1(0, gl.M(58.0f) + (-yacVar.getPaddingTop()) + ibcVar.F, false);
        }
    }
}
