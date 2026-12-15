package defpackage;
public enum z4c extends c7c {
    public z4c() {
        super("ScriptDataEscapeStartDash", 20);
    }

    @Override
    public final void c(m4c m4cVar, ul1 ul1Var) {
        if (ul1Var.m('-')) {
            m4cVar.f('-');
            m4cVar.a(c7c.N);
            return;
        }
        m4cVar.c = c7c.f;
    }
}
