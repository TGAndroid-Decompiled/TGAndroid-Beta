package defpackage;
public enum yse extends wue {
    public yse() {
        super("ScriptDataEscapedEndTagOpen", 25);
    }

    @Override
    public final void c(gse gseVar, yl1 yl1Var) {
        if (yl1Var.o()) {
            gseVar.d(false);
            bse bseVar = gseVar.i;
            char i = yl1Var.i();
            bseVar.getClass();
            bseVar.y(String.valueOf(i));
            gseVar.h.append(yl1Var.i());
            gseVar.a(wue.T);
            return;
        }
        gseVar.h("</");
        gseVar.c = wue.O;
    }
}
