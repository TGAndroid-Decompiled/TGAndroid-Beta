package defpackage;
public enum z2c extends g5c {
    public z2c() {
        super("ScriptDataEndTagOpen", 17);
    }

    @Override
    public final void c(q2c q2cVar, ul1 ul1Var) {
        if (ul1Var.o()) {
            q2cVar.d(false);
            q2cVar.c = g5c.I;
            return;
        }
        q2cVar.h("</");
        q2cVar.c = g5c.f;
    }
}
