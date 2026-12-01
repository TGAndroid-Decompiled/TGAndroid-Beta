package defpackage;
public enum xzb extends s1c {
    public xzb() {
        super("ScriptDataDoubleEscaped", 28);
    }

    @Override
    public final void c(czb czbVar, wk1 wk1Var) {
        char i = wk1Var.i();
        if (i != 0) {
            if (i != '-') {
                if (i != '<') {
                    if (i != 65535) {
                        czbVar.h(wk1Var.g('-', '<', 0));
                        return;
                    }
                    czbVar.l(this);
                    czbVar.c = s1c.a;
                    return;
                }
                czbVar.f(i);
                czbVar.a(s1c.V);
                return;
            }
            czbVar.f(i);
            czbVar.a(s1c.T);
            return;
        }
        czbVar.m(this);
        wk1Var.a();
        czbVar.f((char) 65533);
    }
}
