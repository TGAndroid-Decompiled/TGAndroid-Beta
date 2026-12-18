package defpackage;

import android.content.Context;
public final class x4g implements m4g {
    public final ee6 a;
    public final g4g b;

    public x4g(Context context, g4g g4gVar) {
        this.b = g4gVar;
        t71 t71Var = t71.e;
        ioc.b(context);
        goc c = ioc.a().c(t71Var);
        if (t71.d.contains(new k94("json"))) {
            new ee6(new kof(c, (byte) 6));
        }
        this.a = new ee6(new kof(c, (byte) 7));
    }

    @Override
    public final void a(ty tyVar) {
        jb0 jb0Var;
        this.b.getClass();
        hoc hocVar = (hoc) this.a.get();
        if (tyVar.b) {
            jb0Var = jb0.a(tyVar.l());
        } else {
            jb0Var = new jb0(null, tyVar.l(), i29.b, null);
        }
        hocVar.a(jb0Var, new nhc((byte) 7));
    }
}
