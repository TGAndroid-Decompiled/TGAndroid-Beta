package defpackage;
public enum vzd extends u0e {
    public vzd() {
        super("CommentEnd", 48);
    }

    @Override
    public final void c(eyd eydVar, in1 in1Var) {
        uxd uxdVar = eydVar.n;
        char d = in1Var.d();
        tzd tzdVar = u0e.n0;
        if (d != 0) {
            if (d != '!') {
                if (d != '-') {
                    pyd pydVar = u0e.a;
                    if (d != '>') {
                        if (d != 65535) {
                            eydVar.m(this);
                            StringBuilder sb = uxdVar.e;
                            sb.append("--");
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
                eydVar.m(this);
                uxdVar.e.append('-');
                return;
            }
            eydVar.m(this);
            eydVar.c = u0e.q0;
            return;
        }
        eydVar.m(this);
        StringBuilder sb2 = uxdVar.e;
        sb2.append("--");
        sb2.append((char) 65533);
        eydVar.c = tzdVar;
    }
}
