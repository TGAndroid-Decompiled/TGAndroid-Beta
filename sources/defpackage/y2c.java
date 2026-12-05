package defpackage;
public enum y2c extends f4c {
    public y2c() {
        super("AfterAttributeValue_quoted", 40);
    }

    @Override
    public final void c(p1c p1cVar, jl1 jl1Var) {
        char d = jl1Var.d();
        q2c q2cVar = f4c.X;
        if (d != '\t' && d != '\n' && d != '\f' && d != '\r' && d != ' ') {
            if (d != '/') {
                a2c a2cVar = f4c.a;
                if (d != '>') {
                    if (d != 65535) {
                        p1cVar.m(this);
                        jl1Var.q();
                        p1cVar.c = q2cVar;
                        return;
                    }
                    p1cVar.l(this);
                    p1cVar.c = a2cVar;
                    return;
                }
                p1cVar.k();
                p1cVar.c = a2cVar;
                return;
            }
            p1cVar.c = f4c.f0;
            return;
        }
        p1cVar.c = q2cVar;
    }
}
