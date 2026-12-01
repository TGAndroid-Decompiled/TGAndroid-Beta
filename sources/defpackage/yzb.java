package defpackage;
public enum yzb extends x1c {
    public yzb() {
        super("ScriptDataEscapedLessthanSign", 24);
    }

    @Override
    public final void c(hzb hzbVar, wk1 wk1Var) {
        if (wk1Var.o()) {
            hzbVar.e();
            hzbVar.h.append(wk1Var.i());
            hzbVar.h("<" + wk1Var.i());
            hzbVar.a(x1c.R);
        } else if (wk1Var.m('/')) {
            hzbVar.e();
            hzbVar.a(x1c.P);
        } else {
            hzbVar.f('<');
            hzbVar.c = x1c.L;
        }
    }
}
