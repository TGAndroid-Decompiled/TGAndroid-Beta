package defpackage;
public enum xzd extends u0e {
    public xzd() {
        super("CommentEndBang", 49);
    }

    @Override
    public final void c(eyd eydVar, in1 in1Var) {
        uxd uxdVar = eydVar.n;
        char d = in1Var.d();
        tzd tzdVar = u0e.n0;
        if (d != 0) {
            if (d != '-') {
                pyd pydVar = u0e.a;
                if (d != '>') {
                    if (d != 65535) {
                        StringBuilder sb = uxdVar.e;
                        sb.append("--!");
                        sb.append(d);
                        eydVar.c = tzdVar;
                        return;
                    }
                    eydVar.l(this);
                    eydVar.i();
                    eydVar.c = pydVar;
                    return;
                }
                eydVar.i();
                eydVar.c = pydVar;
                return;
            }
            uxdVar.e.append("--!");
            eydVar.c = u0e.o0;
            return;
        }
        eydVar.m(this);
        StringBuilder sb2 = uxdVar.e;
        sb2.append("--!");
        sb2.append((char) 65533);
        eydVar.c = tzdVar;
    }
}
