package defpackage;

import android.content.Context;
public final class wdf implements ddf {
    public final n46 a;
    public final ncf b;

    public wdf(Context context, ncf ncfVar) {
        this.b = ncfVar;
        r51 r51Var = r51.e;
        f9c.b(context);
        d9c c = f9c.a().c(r51Var);
        if (r51.d.contains(new z34("json"))) {
            new n46(new p7f(c, (byte) 4));
        }
        this.a = new n46(new p7f(c, (byte) 5));
    }

    @Override
    public final void a(qx qxVar) {
        p90 p90Var;
        this.b.getClass();
        e9c e9cVar = (e9c) this.a.get();
        if (qxVar.b) {
            p90Var = p90.a(qxVar.k());
        } else {
            p90Var = new p90(null, qxVar.k(), cq8.b, null);
        }
        e9cVar.a(p90Var, new llb((byte) 21));
    }
}
