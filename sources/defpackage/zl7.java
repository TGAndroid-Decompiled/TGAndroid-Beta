package defpackage;

import j$.util.Objects;
public final class zl7 {
    public final m7c a;
    public final v7c b;
    public final u7c c;
    public final dcc d;
    public final boolean e;
    public final boolean f;
    public int g;
    public cr4 h;

    public zl7(m7c m7cVar, v7c v7cVar, u7c u7cVar) {
        boolean z;
        dcc dccVar;
        this.a = m7cVar;
        this.b = v7cVar;
        this.c = u7cVar;
        int i = m7cVar.b;
        cr4 cr4Var = m7cVar.g;
        if (i == 2) {
            z = true;
        } else {
            z = false;
        }
        this.e = z;
        this.f = Objects.equals(cr4Var.t, "application/x-itut-t35");
        if ("audio/true-hd".equals(cr4Var.t)) {
            dccVar = new dcc();
        } else {
            dccVar = null;
        }
        this.d = dccVar;
    }
}
