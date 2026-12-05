package defpackage;
public enum z3c extends f4c {
    public z3c() {
        super("BogusDoctype", 65);
    }

    @Override
    public final void c(p1c p1cVar, jl1 jl1Var) {
        char d = jl1Var.d();
        a2c a2cVar = f4c.a;
        if (d != '>') {
            if (d != 65535) {
                return;
            }
            p1cVar.j();
            p1cVar.c = a2cVar;
            return;
        }
        p1cVar.j();
        p1cVar.c = a2cVar;
    }
}
