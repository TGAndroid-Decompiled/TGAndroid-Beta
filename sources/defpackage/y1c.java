package defpackage;
public enum y1c extends f4c {
    public y1c() {
        super("ScriptDataEndTagOpen", 17);
    }

    @Override
    public final void c(p1c p1cVar, jl1 jl1Var) {
        if (jl1Var.o()) {
            p1cVar.d(false);
            p1cVar.c = f4c.I;
            return;
        }
        p1cVar.h("</");
        p1cVar.c = f4c.f;
    }
}
