package defpackage;
public enum x3c extends g5c {
    public x3c() {
        super("Rcdata", 2);
    }

    @Override
    public final void c(q2c q2cVar, ul1 ul1Var) {
        char i = ul1Var.i();
        if (i != 0) {
            if (i != '&') {
                if (i != '<') {
                    if (i != 65535) {
                        q2cVar.h(ul1Var.g('&', '<', 0));
                        return;
                    } else {
                        q2cVar.g(new i2c());
                        return;
                    }
                }
                q2cVar.a(g5c.s);
                return;
            }
            q2cVar.a(g5c.d);
            return;
        }
        q2cVar.m(this);
        ul1Var.a();
        q2cVar.f((char) 65533);
    }
}
