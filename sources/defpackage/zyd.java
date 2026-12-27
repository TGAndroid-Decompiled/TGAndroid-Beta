package defpackage;
public enum zyd extends u0e {
    public zyd() {
        super("ScriptDataDoubleEscaped", 28);
    }

    @Override
    public final void c(eyd eydVar, in1 in1Var) {
        char i = in1Var.i();
        if (i != 0) {
            if (i != '-') {
                if (i != '<') {
                    if (i != 65535) {
                        eydVar.h(in1Var.g('-', '<', 0));
                        return;
                    }
                    eydVar.l(this);
                    eydVar.c = u0e.a;
                    return;
                }
                eydVar.f(i);
                eydVar.a(u0e.Y);
                return;
            }
            eydVar.f(i);
            eydVar.a(u0e.W);
            return;
        }
        eydVar.m(this);
        in1Var.a();
        eydVar.f((char) 65533);
    }
}
