package defpackage;

import android.content.Context;
public final class xgi implements mgi {
    public final d96 a;
    public final ggi b;

    public xgi(Context context, ggi ggiVar) {
        this.b = ggiVar;
        j71 j71Var = j71.e;
        p0f.b(context);
        n0f c = p0f.a().c(j71Var);
        if (j71.d.contains(new v64("json"))) {
            new d96(new l0i(c, (byte) 6));
        }
        this.a = new d96(new l0i(c, (byte) 7));
    }

    @Override
    public final void a(cz czVar) {
        rb0 rb0Var;
        this.b.getClass();
        o0f o0fVar = (o0f) this.a.get();
        if (czVar.b) {
            rb0Var = rb0.a(czVar.k());
        } else {
            rb0Var = new rb0(null, czVar.k(), dv8.b, null);
        }
        o0fVar.a(rb0Var, new wte((byte) 7));
    }
}
