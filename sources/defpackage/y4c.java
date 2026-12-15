package defpackage;
public enum y4c extends a7c {
    public y4c() {
        super("ScriptDataEscaped", 21);
    }

    @Override
    public final void c(k4c k4cVar, ul1 ul1Var) {
        if (ul1Var.j()) {
            k4cVar.l(this);
            k4cVar.c = a7c.a;
            return;
        }
        char i = ul1Var.i();
        if (i != 0) {
            if (i != '-') {
                if (i != '<') {
                    k4cVar.h(ul1Var.g('-', '<', 0));
                    return;
                } else {
                    k4cVar.a(a7c.O);
                    return;
                }
            }
            k4cVar.f('-');
            k4cVar.a(a7c.M);
            return;
        }
        k4cVar.m(this);
        ul1Var.a();
        k4cVar.f((char) 65533);
    }
}
