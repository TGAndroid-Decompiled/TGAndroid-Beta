package defpackage;
public enum vyd extends u0e {
    public vyd() {
        super("ScriptDataEscapedLessthanSign", 24);
    }

    @Override
    public final void c(eyd eydVar, in1 in1Var) {
        if (in1Var.o()) {
            eydVar.e();
            eydVar.h.append(in1Var.i());
            eydVar.h("<" + in1Var.i());
            eydVar.a(u0e.U);
        } else if (in1Var.m('/')) {
            eydVar.e();
            eydVar.a(u0e.S);
        } else {
            eydVar.f('<');
            eydVar.c = u0e.O;
        }
    }
}
