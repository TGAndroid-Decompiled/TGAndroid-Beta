package defpackage;

import android.content.Context;
public final class z7f implements v6f {
    public final n46 a;
    public final n5f b;

    public z7f(Context context, n5f n5fVar) {
        this.b = n5fVar;
        r51 r51Var = r51.e;
        f9c.b(context);
        d9c c = f9c.a().c(r51Var);
        if (r51.d.contains(new z34("json"))) {
            new n46(new p7f(c, (byte) 0));
        }
        this.a = new n46(new p7f(c, (byte) 1));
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
