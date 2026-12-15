package defpackage;
public enum x4c extends e7c {
    public x4c() {
        super("ScriptDataEndTagOpen", 17);
    }

    @Override
    public final void c(o4c o4cVar, ul1 ul1Var) {
        if (ul1Var.o()) {
            o4cVar.d(false);
            o4cVar.c = e7c.I;
            return;
        }
        o4cVar.h("</");
        o4cVar.c = e7c.f;
    }
}
