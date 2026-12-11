package defpackage;
public enum x2c extends a5c {
    public x2c() {
        super("ScriptDataEscapeStartDash", 20);
    }

    @Override
    public final void c(k2c k2cVar, rl1 rl1Var) {
        if (rl1Var.m('-')) {
            k2cVar.f('-');
            k2cVar.a(a5c.N);
            return;
        }
        k2cVar.c = a5c.f;
    }
}
