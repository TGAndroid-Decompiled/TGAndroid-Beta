package defpackage;
public enum wzb extends v1c {
    public wzb() {
        super("ScriptDataEscapedLessthanSign", 24);
    }

    @Override
    public final void c(fzb fzbVar, wk1 wk1Var) {
        if (wk1Var.o()) {
            fzbVar.e();
            fzbVar.h.append(wk1Var.i());
            fzbVar.h("<" + wk1Var.i());
            fzbVar.a(v1c.R);
        } else if (wk1Var.m('/')) {
            fzbVar.e();
            fzbVar.a(v1c.P);
        } else {
            fzbVar.f('<');
            fzbVar.c = v1c.L;
        }
    }
}
