package defpackage;
public enum vzb extends x1c {
    public vzb() {
        super("ScriptDataEscaped", 21);
    }

    @Override
    public final void c(hzb hzbVar, wk1 wk1Var) {
        if (wk1Var.j()) {
            hzbVar.l(this);
            hzbVar.c = x1c.a;
            return;
        }
        char i = wk1Var.i();
        if (i != 0) {
            if (i != '-') {
                if (i != '<') {
                    hzbVar.h(wk1Var.g('-', '<', 0));
                    return;
                } else {
                    hzbVar.a(x1c.O);
                    return;
                }
            }
            hzbVar.f('-');
            hzbVar.a(x1c.M);
            return;
        }
        hzbVar.m(this);
        wk1Var.a();
        hzbVar.f((char) 65533);
    }
}
