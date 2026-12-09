package defpackage;
public enum w2c extends g5c {
    public w2c() {
        super("RawtextEndTagOpen", 14);
    }

    @Override
    public final void c(q2c q2cVar, ul1 ul1Var) {
        if (ul1Var.o()) {
            q2cVar.d(false);
            q2cVar.c = g5c.F;
            return;
        }
        q2cVar.h("</");
        q2cVar.c = g5c.e;
    }
}
