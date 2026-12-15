package defpackage;
public enum w6c extends c7c {
    public w6c() {
        super("BogusDoctype", 65);
    }

    @Override
    public final void c(m4c m4cVar, ul1 ul1Var) {
        char d = ul1Var.d();
        x4c x4cVar = c7c.a;
        if (d != '>') {
            if (d != 65535) {
                return;
            }
            m4cVar.j();
            m4cVar.c = x4cVar;
            return;
        }
        m4cVar.j();
        m4cVar.c = x4cVar;
    }
}
