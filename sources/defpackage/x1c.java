package defpackage;
public enum x1c extends f4c {
    public x1c() {
        super("ScriptDataLessthanSign", 16);
    }

    @Override
    public final void c(p1c p1cVar, jl1 jl1Var) {
        char d = jl1Var.d();
        if (d != '!') {
            if (d != '/') {
                p1cVar.h("<");
                jl1Var.q();
                p1cVar.c = f4c.f;
                return;
            }
            p1cVar.e();
            p1cVar.c = f4c.H;
            return;
        }
        p1cVar.h("<!");
        p1cVar.c = f4c.J;
    }
}
