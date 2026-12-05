package defpackage;
public enum z2c extends f4c {
    public z2c() {
        super("SelfClosingStartTag", 41);
    }

    @Override
    public final void c(p1c p1cVar, jl1 jl1Var) {
        char d = jl1Var.d();
        a2c a2cVar = f4c.a;
        if (d != '>') {
            if (d != 65535) {
                p1cVar.m(this);
                jl1Var.q();
                p1cVar.c = f4c.X;
                return;
            }
            p1cVar.l(this);
            p1cVar.c = a2cVar;
            return;
        }
        p1cVar.i.l = true;
        p1cVar.k();
        p1cVar.c = a2cVar;
    }
}
