package defpackage;
public final class xqc {
    public final grc a;
    public final jrc b;

    public xqc(jrc jrcVar, grc grcVar) {
        this.b = jrcVar;
        this.a = grcVar;
    }

    public final int a() {
        return this.b.s.w;
    }

    public final void b(boolean z) {
        jrc jrcVar = this.b;
        zqc zqcVar = jrcVar.n;
        if (z) {
            zo9 adapter = zqcVar.getAdapter();
            pob pobVar = jrcVar.w;
            if (adapter != pobVar) {
                zqcVar.setAdapter(pobVar);
            } else {
                return;
            }
        } else {
            zo9 adapter2 = zqcVar.getAdapter();
            irc ircVar = jrcVar.s;
            if (adapter2 != ircVar) {
                zqcVar.setAdapter(ircVar);
            } else {
                return;
            }
        }
        if (zqcVar.getAdapter().b() > 0) {
            jrcVar.r.h1(0, cn.M(58.0f) + (-zqcVar.getPaddingTop()) + jrcVar.I, false);
        }
    }
}
