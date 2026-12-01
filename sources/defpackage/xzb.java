package defpackage;
public enum xzb extends v1c {
    public xzb() {
        super("ScriptDataEscapedEndTagOpen", 25);
    }

    @Override
    public final void c(fzb fzbVar, wk1 wk1Var) {
        if (wk1Var.o()) {
            fzbVar.d(false);
            azb azbVar = fzbVar.i;
            char i = wk1Var.i();
            azbVar.getClass();
            azbVar.y(String.valueOf(i));
            fzbVar.h.append(wk1Var.i());
            fzbVar.a(v1c.Q);
            return;
        }
        fzbVar.h("</");
        fzbVar.c = v1c.L;
    }
}
