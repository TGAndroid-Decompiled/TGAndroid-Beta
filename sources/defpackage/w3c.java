package defpackage;
public enum w3c extends g5c {
    public w3c() {
        super("AttributeValue_singleQuoted", 38);
    }

    @Override
    public final void c(q2c q2cVar, ul1 ul1Var) {
        String g = ul1Var.g(g5c.F0);
        int length = g.length();
        l2c l2cVar = q2cVar.i;
        if (length > 0) {
            l2cVar.w(g);
        } else {
            l2cVar.j = true;
        }
        char d = ul1Var.d();
        if (d != 0) {
            if (d != 65535) {
                if (d != '&') {
                    if (d != '\'') {
                        q2cVar.i.v(d);
                        return;
                    } else {
                        q2cVar.c = g5c.e0;
                        return;
                    }
                }
                int[] c = q2cVar.c('\'', true);
                l2c l2cVar2 = q2cVar.i;
                if (c != null) {
                    l2cVar2.x(c);
                    return;
                } else {
                    l2cVar2.v('&');
                    return;
                }
            }
            q2cVar.l(this);
            q2cVar.c = g5c.a;
            return;
        }
        q2cVar.m(this);
        q2cVar.i.v((char) 65533);
    }
}
