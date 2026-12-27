package defpackage;
public enum wyd extends u0e {
    public wyd() {
        super("ScriptDataEscapedEndTagOpen", 25);
    }

    @Override
    public final void c(eyd eydVar, in1 in1Var) {
        if (in1Var.o()) {
            eydVar.d(false);
            zxd zxdVar = eydVar.i;
            char i = in1Var.i();
            zxdVar.getClass();
            zxdVar.y(String.valueOf(i));
            eydVar.h.append(in1Var.i());
            eydVar.a(u0e.T);
            return;
        }
        eydVar.h("</");
        eydVar.c = u0e.O;
    }
}
