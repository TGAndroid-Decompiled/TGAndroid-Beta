package defpackage;
public enum wse extends wue {
    public wse() {
        super("ScriptDataEscapedDashDash", 23);
    }

    @Override
    public final void c(gse gseVar, yl1 yl1Var) {
        if (yl1Var.j()) {
            gseVar.l(this);
            gseVar.c = wue.a;
            return;
        }
        char d = yl1Var.d();
        use useVar = wue.O;
        if (d != 0) {
            if (d != '-') {
                if (d != '<') {
                    if (d != '>') {
                        gseVar.f(d);
                        gseVar.c = useVar;
                        return;
                    }
                    gseVar.f(d);
                    gseVar.c = wue.f;
                    return;
                }
                gseVar.c = wue.R;
                return;
            }
            gseVar.f(d);
            return;
        }
        gseVar.m(this);
        gseVar.f((char) 65533);
        gseVar.c = useVar;
    }
}
