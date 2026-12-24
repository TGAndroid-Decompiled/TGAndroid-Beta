package defpackage;
public enum xfc extends rhc {
    public xfc() {
        super("CharacterReferenceInData", 1);
    }

    @Override
    public final void c(bfc bfcVar, on1 on1Var) {
        int[] c = bfcVar.c(null, false);
        if (c == null) {
            bfcVar.f('&');
        } else {
            bfcVar.h(new String(c, 0, c.length));
        }
        bfcVar.c = rhc.a;
    }
}
