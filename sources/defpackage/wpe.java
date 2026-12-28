package defpackage;
public enum wpe extends vre {
    public wpe() {
        super("ScriptDataEscapedLessthanSign", 24);
    }

    @Override
    public final void c(fpe fpeVar, xl1 xl1Var) {
        if (xl1Var.o()) {
            fpeVar.e();
            fpeVar.h.append(xl1Var.i());
            fpeVar.h("<" + xl1Var.i());
            fpeVar.a(vre.U);
        } else if (xl1Var.m('/')) {
            fpeVar.e();
            fpeVar.a(vre.S);
        } else {
            fpeVar.f('<');
            fpeVar.c = vre.O;
        }
    }
}
