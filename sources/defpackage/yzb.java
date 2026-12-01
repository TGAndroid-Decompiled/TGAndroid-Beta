package defpackage;
public enum yzb extends s1c {
    public yzb() {
        super("CharacterReferenceInData", 1);
    }

    @Override
    public final void c(czb czbVar, wk1 wk1Var) {
        int[] c = czbVar.c(null, false);
        if (c == null) {
            czbVar.f('&');
        } else {
            czbVar.h(new String(c, 0, c.length));
        }
        czbVar.c = s1c.a;
    }
}
