package defpackage;
public final class yfc {
    public final hgc a;
    public final kgc b;

    public yfc(kgc kgcVar, hgc hgcVar) {
        this.b = kgcVar;
        this.a = hgcVar;
    }

    public final int a() {
        return this.b.s.w;
    }

    public final void b(boolean z) {
        kgc kgcVar = this.b;
        agc agcVar = kgcVar.n;
        if (z) {
            ig9 adapter = agcVar.getAdapter();
            xeb xebVar = kgcVar.w;
            if (adapter != xebVar) {
                agcVar.setAdapter(xebVar);
            } else {
                return;
            }
        } else {
            ig9 adapter2 = agcVar.getAdapter();
            jgc jgcVar = kgcVar.s;
            if (adapter2 != jgcVar) {
                agcVar.setAdapter(jgcVar);
            } else {
                return;
            }
        }
        if (agcVar.getAdapter().b() > 0) {
            kgcVar.r.h1(0, bm.M(58.0f) + (-agcVar.getPaddingTop()) + kgcVar.F, false);
        }
    }
}
