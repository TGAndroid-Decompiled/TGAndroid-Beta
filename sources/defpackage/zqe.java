package defpackage;
public enum zqe extends vre {
    public zqe() {
        super("Doctype", 50);
    }

    @Override
    public final void c(fpe fpeVar, xl1 xl1Var) {
        char d = xl1Var.d();
        are areVar = vre.s0;
        if (d != '\t' && d != '\n' && d != '\f' && d != '\r' && d != ' ') {
            if (d != '>') {
                if (d != 65535) {
                    fpeVar.m(this);
                    fpeVar.c = areVar;
                    return;
                }
                fpeVar.l(this);
            }
            fpeVar.m(this);
            fpeVar.m.s();
            fpeVar.j();
            fpeVar.c = vre.a;
            return;
        }
        fpeVar.c = areVar;
    }
}
