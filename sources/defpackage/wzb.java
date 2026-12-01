package defpackage;
public enum wzb extends x1c {
    public wzb() {
        super("ScriptDataEscapedDash", 22);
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
                    hzbVar.f(d);
                    hzbVar.c = vzbVar;
                    return;
                }
                hzbVar.c = x1c.O;
                return;
            }
            hzbVar.f(d);
            hzbVar.c = x1c.N;
            return;
        }
        hzbVar.m(this);
        hzbVar.f((char) 65533);
        hzbVar.c = vzbVar;
    }
}
