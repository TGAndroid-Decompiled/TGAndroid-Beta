package defpackage;
public enum y0c extends q2c {
    public y0c() {
        super("ScriptDataDoubleEscapedDashDash", 30);
    }

    @Override
    public final void c(a0c a0cVar, jl1 jl1Var) {
        char d = jl1Var.d();
        v0c v0cVar = q2c.S;
        if (d != 0) {
            if (d != '-') {
                if (d != '<') {
                    if (d != '>') {
                        if (d != 65535) {
                            a0cVar.f(d);
                            a0cVar.c = v0cVar;
                            return;
                        }
                        a0cVar.l(this);
                        a0cVar.c = q2c.a;
                        return;
                    }
                    a0cVar.f(d);
                    a0cVar.c = q2c.f;
                    return;
                }
                a0cVar.f(d);
                a0cVar.c = q2c.V;
                return;
            }
            a0cVar.f(d);
            return;
        }
        a0cVar.m(this);
        a0cVar.f((char) 65533);
        a0cVar.c = v0cVar;
    }
}
