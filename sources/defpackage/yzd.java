package defpackage;
public enum yzd extends u0e {
    public yzd() {
        super("Doctype", 50);
    }

    @Override
    public final void c(eyd eydVar, in1 in1Var) {
        char d = in1Var.d();
        zzd zzdVar = u0e.s0;
        if (d != '\t' && d != '\n' && d != '\f' && d != '\r' && d != ' ') {
            if (d != '>') {
                if (d != 65535) {
                    eydVar.m(this);
                    eydVar.c = zzdVar;
                    return;
                }
                eydVar.l(this);
            }
            eydVar.m(this);
            eydVar.m.s();
            eydVar.j();
            eydVar.c = u0e.a;
            return;
        }
        eydVar.c = zzdVar;
    }
}
