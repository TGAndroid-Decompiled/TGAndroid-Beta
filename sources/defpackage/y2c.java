package defpackage;
public enum y2c extends g5c {
    public y2c() {
        super("ScriptDataLessthanSign", 16);
    }

    @Override
    public final void c(q2c q2cVar, ul1 ul1Var) {
        char d = ul1Var.d();
        if (d != '!') {
            if (d != '/') {
                q2cVar.h("<");
                ul1Var.q();
                q2cVar.c = g5c.f;
                return;
            }
            q2cVar.e();
            q2cVar.c = g5c.H;
            return;
        }
        q2cVar.h("<!");
        q2cVar.c = g5c.J;
    }
}
