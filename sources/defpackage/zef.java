package defpackage;

import android.content.Context;
public final class zef implements gef {
    public final k56 a;
    public final qdf b;

    public zef(Context context, qdf qdfVar) {
        this.b = qdfVar;
        c61 c61Var = c61.e;
        nac.b(context);
        lac c = nac.a().c(c61Var);
        if (c61.d.contains(new v44("json"))) {
            new k56(new s8f(c, (byte) 4));
        }
        this.a = new k56(new s8f(c, (byte) 5));
    }

    @Override
    public final void a(px pxVar) {
        z90 z90Var;
        this.b.getClass();
        mac macVar = (mac) this.a.get();
        if (pxVar.b) {
            z90Var = z90.a(pxVar.k());
        } else {
            z90Var = new z90(null, pxVar.k(), hr8.b, null);
        }
        macVar.a(z90Var, new rmb((byte) 21));
    }
}
