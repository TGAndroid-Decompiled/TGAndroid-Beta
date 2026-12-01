package defpackage;
public enum zzb extends x1c {
    public zzb() {
        super("ScriptDataEscapedEndTagOpen", 25);
    }

    @Override
    public final void c(hzb hzbVar, wk1 wk1Var) {
        if (wk1Var.o()) {
            hzbVar.d(false);
            czb czbVar = hzbVar.i;
            char i = wk1Var.i();
            czbVar.getClass();
            czbVar.y(String.valueOf(i));
            hzbVar.h.append(wk1Var.i());
            hzbVar.a(x1c.Q);
            return;
        }
        hzbVar.h("</");
        hzbVar.c = x1c.L;
    }
}
