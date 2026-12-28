package defpackage;
public enum xpe extends vre {
    public xpe() {
        super("ScriptDataEscapedEndTagOpen", 25);
    }

    @Override
    public final void c(fpe fpeVar, xl1 xl1Var) {
        if (xl1Var.o()) {
            fpeVar.d(false);
            ape apeVar = fpeVar.i;
            char i = xl1Var.i();
            apeVar.getClass();
            apeVar.y(String.valueOf(i));
            fpeVar.h.append(xl1Var.i());
            fpeVar.a(vre.T);
            return;
        }
        fpeVar.h("</");
        fpeVar.c = vre.O;
    }
}
