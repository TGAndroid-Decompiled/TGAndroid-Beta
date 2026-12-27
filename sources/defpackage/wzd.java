package defpackage;
public enum wzd extends u0e {
    public wzd() {
        super("CharacterReferenceInRcdata", 3);
    }

    @Override
    public final void c(eyd eydVar, in1 in1Var) {
        int[] c = eydVar.c(null, false);
        if (c == null) {
            eydVar.f('&');
        } else {
            eydVar.h(new String(c, 0, c.length));
        }
        eydVar.c = u0e.c;
    }
}
