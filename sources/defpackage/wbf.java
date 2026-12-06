package defpackage;

import android.content.Context;
public final class wbf implements saf {
    public final u66 a;
    public final j9f b;

    public wbf(Context context, j9f j9fVar) {
        this.b = j9fVar;
        u61 u61Var = u61.e;
        adc.b(context);
        ycc c = adc.a().c(u61Var);
        if (u61.d.contains(new v54("json"))) {
            new u66(new mbf(c, (byte) 0));
        }
        this.a = new u66(new mbf(c, (byte) 1));
    }

    @Override
    public final void a(jy jyVar) {
        sa0 sa0Var;
        this.b.getClass();
        zcc zccVar = (zcc) this.a.get();
        if (jyVar.b) {
            sa0Var = sa0.a(jyVar.k());
        } else {
            sa0Var = new sa0(null, jyVar.k(), mt8.b, null);
        }
        zccVar.a(sa0Var, new fpb((byte) 26));
    }
}
