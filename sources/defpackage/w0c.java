package defpackage;
public enum w0c extends x1c {
    public w0c() {
        super("Comment", 46);
    }

    @Override
    public final void c(hzb hzbVar, wk1 wk1Var) {
        xyb xybVar = hzbVar.n;
        char i = wk1Var.i();
        if (i != 0) {
            if (i != '-') {
                if (i != 65535) {
                    xybVar.e.append(wk1Var.g('-', 0));
                    return;
                }
                hzbVar.l(this);
                hzbVar.i();
                hzbVar.c = x1c.a;
                return;
            }
            hzbVar.a(x1c.l0);
            return;
        }
        hzbVar.m(this);
        wk1Var.a();
        xybVar.e.append((char) 65533);
    }
}
