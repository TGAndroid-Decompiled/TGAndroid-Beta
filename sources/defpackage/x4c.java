package defpackage;
public enum x4c extends a7c {
    public x4c() {
        super("ScriptDataEscapeStartDash", 20);
    }

    @Override
    public final void c(k4c k4cVar, ul1 ul1Var) {
        if (ul1Var.m('-')) {
            k4cVar.f('-');
            k4cVar.a(a7c.N);
            return;
        }
        k4cVar.c = a7c.f;
    }
}
