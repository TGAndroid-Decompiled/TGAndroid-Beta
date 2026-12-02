package defpackage;
public enum y1c extends q2c {
    public y1c() {
        super("AfterDoctypePublicKeyword", 54);
    }

    @Override
    public final void c(a0c a0cVar, jl1 jl1Var) {
        char d = jl1Var.d();
        if (d != '\t' && d != '\n' && d != '\f' && d != '\r' && d != ' ') {
            if (d != '\"') {
                if (d != '\'') {
                    l0c l0cVar = q2c.a;
                    if (d != '>') {
                        if (d != 65535) {
                            a0cVar.m(this);
                            a0cVar.c = q2c.D0;
                            return;
                        }
                        a0cVar.l(this);
                        a0cVar.j();
                        a0cVar.c = l0cVar;
                        return;
                    }
                    a0cVar.m(this);
                    a0cVar.j();
                    a0cVar.c = l0cVar;
                    return;
                }
                a0cVar.m(this);
                a0cVar.c = q2c.v0;
                return;
            }
            a0cVar.m(this);
            a0cVar.c = q2c.u0;
            return;
        }
        a0cVar.c = q2c.t0;
    }
}
