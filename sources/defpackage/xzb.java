package defpackage;
public enum xzb extends x1c {
    public xzb() {
        super("ScriptDataEscapedDashDash", 23);
    }

    @Override
    public final void c(hzb hzbVar, wk1 wk1Var) {
        if (wk1Var.j()) {
            hzbVar.l(this);
            hzbVar.c = x1c.a;
            return;
        }
        char d = wk1Var.d();
        vzb vzbVar = x1c.L;
        if (d != 0) {
            if (d != '-') {
                if (d != '<') {
                    if (d != '>') {
                        hzbVar.f(d);
                        hzbVar.c = vzbVar;
                        return;
                    }
                    hzbVar.f(d);
                    hzbVar.c = x1c.f;
                    return;
                }
                hzbVar.c = x1c.O;
                return;
            }
            hzbVar.f(d);
            return;
        }
        hzbVar.m(this);
        hzbVar.f((char) 65533);
        hzbVar.c = vzbVar;
    }
}
