package defpackage;
public enum y7c extends t9c {
    public y7c() {
        super("ScriptDataDoubleEscaped", 28);
    }

    @Override
    public final void c(d7c d7cVar, rl1 rl1Var) {
        char i = rl1Var.i();
        if (i != 0) {
            if (i != '-') {
                if (i != '<') {
                    if (i != 65535) {
                        d7cVar.h(rl1Var.g('-', '<', 0));
                        return;
                    }
                    d7cVar.l(this);
                    d7cVar.c = t9c.a;
                    return;
                }
                d7cVar.f(i);
                d7cVar.a(t9c.V);
                return;
            }
            d7cVar.f(i);
            d7cVar.a(t9c.T);
            return;
        }
        d7cVar.m(this);
        rl1Var.a();
        d7cVar.f((char) 65533);
    }
}
