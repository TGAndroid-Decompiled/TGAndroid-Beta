package defpackage;
public enum x0c extends v1c {
    public x0c() {
        super("CharacterReferenceInRcdata", 3);
    }

    @Override
    public final void c(fzb fzbVar, wk1 wk1Var) {
        int[] c = fzbVar.c(null, false);
        if (c == null) {
            fzbVar.f('&');
        } else {
            fzbVar.h(new String(c, 0, c.length));
        }
        fzbVar.c = v1c.c;
    }
}
