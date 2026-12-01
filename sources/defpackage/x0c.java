package defpackage;
public enum x0c extends x1c {
    public x0c() {
        super("CommentEndDash", 47);
    }

    @Override
    public final void c(hzb hzbVar, wk1 wk1Var) {
        xyb xybVar = hzbVar.n;
        char d = wk1Var.d();
        w0c w0cVar = x1c.k0;
        if (d != 0) {
            if (d != '-') {
                if (d != 65535) {
                    StringBuilder sb = xybVar.e;
                    sb.append('-');
                    sb.append(d);
                    hzbVar.c = w0cVar;
                    return;
                }
                hzbVar.l(this);
                hzbVar.i();
                hzbVar.c = x1c.a;
                return;
            }
            hzbVar.c = x1c.m0;
            return;
        }
        hzbVar.m(this);
        StringBuilder sb2 = xybVar.e;
        sb2.append('-');
        sb2.append((char) 65533);
        hzbVar.c = w0cVar;
    }
}
