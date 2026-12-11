package defpackage;
public enum y2c extends a5c {
    public y2c() {
        super("ScriptDataEscaped", 21);
    }

    @Override
    public final void c(k2c k2cVar, rl1 rl1Var) {
        if (rl1Var.j()) {
            k2cVar.l(this);
            k2cVar.c = a5c.a;
            return;
        }
        char i = rl1Var.i();
        if (i != 0) {
            if (i != '-') {
                if (i != '<') {
                    k2cVar.h(rl1Var.g('-', '<', 0));
                    return;
                } else {
                    k2cVar.a(a5c.O);
                    return;
                }
            }
            k2cVar.f('-');
            k2cVar.a(a5c.M);
            return;
        }
        k2cVar.m(this);
        rl1Var.a();
        k2cVar.f((char) 65533);
    }
}
