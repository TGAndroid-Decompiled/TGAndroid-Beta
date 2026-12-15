package defpackage;
public enum w5c extends c7c {
    public w5c() {
        super("SelfClosingStartTag", 41);
    }

    @Override
    public final void c(m4c m4cVar, ul1 ul1Var) {
        char d = ul1Var.d();
        x4c x4cVar = c7c.a;
        if (d != '>') {
            if (d != 65535) {
                m4cVar.m(this);
                ul1Var.q();
                m4cVar.c = c7c.X;
                return;
            }
            m4cVar.l(this);
            m4cVar.c = x4cVar;
            return;
        }
        m4cVar.i.l = true;
        m4cVar.k();
        m4cVar.c = x4cVar;
    }
}
