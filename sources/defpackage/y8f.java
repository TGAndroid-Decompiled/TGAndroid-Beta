package defpackage;

import android.content.Context;
public final class y8f implements u7f {
    public final k56 a;
    public final m6f b;

    public y8f(Context context, m6f m6fVar) {
        this.b = m6fVar;
        c61 c61Var = c61.e;
        hac.b(context);
        fac c = hac.a().c(c61Var);
        if (c61.d.contains(new v44("json"))) {
            new k56(new o8f(c, (byte) 0));
        }
        this.a = new k56(new o8f(c, (byte) 1));
    }

    @Override
    public final void a(px pxVar) {
        z90 z90Var;
        this.b.getClass();
        gac gacVar = (gac) this.a.get();
        if (pxVar.b) {
            z90Var = z90.a(pxVar.k());
        } else {
            z90Var = new z90(null, pxVar.k(), dr8.b, null);
        }
        gacVar.a(z90Var, new nmb((byte) 21));
    }
}
