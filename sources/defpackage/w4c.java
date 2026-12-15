package defpackage;
public enum w4c extends e7c {
    public w4c() {
        super("ScriptDataLessthanSign", 16);
    }

    @Override
    public final void c(o4c o4cVar, ul1 ul1Var) {
        char d = ul1Var.d();
        if (d != '!') {
            if (d != '/') {
                o4cVar.h("<");
                ul1Var.q();
                o4cVar.c = e7c.f;
                return;
            }
            o4cVar.e();
            o4cVar.c = e7c.H;
            return;
        }
        o4cVar.h("<!");
        o4cVar.c = e7c.J;
    }
}
