package defpackage;
public enum y4c extends t6c {
    public y4c() {
        super("ScriptDataDoubleEscaped", 28);
    }

    @Override
    public final void c(d4c d4cVar, ul1 ul1Var) {
        char i = ul1Var.i();
        if (i != 0) {
            if (i != '-') {
                if (i != '<') {
                    if (i != 65535) {
                        d4cVar.h(ul1Var.g('-', '<', 0));
                        return;
                    }
                    d4cVar.l(this);
                    d4cVar.c = t6c.a;
                    return;
                }
                d4cVar.f(i);
                d4cVar.a(t6c.V);
                return;
            }
            d4cVar.f(i);
            d4cVar.a(t6c.T);
            return;
        }
        d4cVar.m(this);
        ul1Var.a();
        d4cVar.f((char) 65533);
    }
}
