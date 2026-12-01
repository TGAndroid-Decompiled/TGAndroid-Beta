package defpackage;
public enum vzb extends v1c {
    public vzb() {
        super("ScriptDataEscapedDashDash", 23);
    }

    @Override
    public final void c(fzb fzbVar, wk1 wk1Var) {
        if (wk1Var.j()) {
            fzbVar.l(this);
            fzbVar.c = v1c.a;
            return;
        }
        char d = wk1Var.d();
        tzb tzbVar = v1c.L;
        if (d != 0) {
            if (d != '-') {
                if (d != '<') {
                    if (d != '>') {
                        fzbVar.f(d);
                        fzbVar.c = tzbVar;
                        return;
                    }
                    fzbVar.f(d);
                    fzbVar.c = v1c.f;
                    return;
                }
                fzbVar.c = v1c.O;
                return;
            }
            fzbVar.f(d);
            return;
        }
        fzbVar.m(this);
        fzbVar.f((char) 65533);
        fzbVar.c = tzbVar;
    }
}
