package defpackage;
public final class ydc {
    public final hec a;
    public final kec b;

    public ydc(kec kecVar, hec hecVar) {
        this.b = kecVar;
        this.a = hecVar;
    }

    public final int a() {
        return this.b.s.w;
    }

    public final void b(boolean z) {
        kec kecVar = this.b;
        aec aecVar = kecVar.n;
        if (z) {
            df9 adapter = aecVar.getAdapter();
            hdb hdbVar = kecVar.w;
            if (adapter != hdbVar) {
                aecVar.setAdapter(hdbVar);
            } else {
                return;
            }
        } else {
            df9 adapter2 = aecVar.getAdapter();
            jec jecVar = kecVar.s;
            if (adapter2 != jecVar) {
                aecVar.setAdapter(jecVar);
            } else {
                return;
            }
        }
        if (aecVar.getAdapter().b() > 0) {
            kecVar.r.h1(0, am.M(58.0f) + (-aecVar.getPaddingTop()) + kecVar.F, false);
        }
    }
}
