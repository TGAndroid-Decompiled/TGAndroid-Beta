package defpackage;
public enum w3c extends f4c {
    public w3c() {
        super("DoctypeSystemIdentifier_doubleQuoted", 62);
    }

    @Override
    public final void c(p1c p1cVar, jl1 jl1Var) {
        g1c g1cVar = p1cVar.m;
        char d = jl1Var.d();
        if (d != 0) {
            if (d != '\"') {
                a2c a2cVar = f4c.a;
                if (d != '>') {
                    if (d != 65535) {
                        g1cVar.g.append(d);
                        return;
                    }
                    p1cVar.l(this);
                    p1cVar.j();
                    p1cVar.c = a2cVar;
                    return;
                }
                p1cVar.m(this);
                p1cVar.j();
                p1cVar.c = a2cVar;
                return;
            }
            p1cVar.c = f4c.C0;
            return;
        }
        p1cVar.m(this);
        g1cVar.g.append((char) 65533);
    }
}
