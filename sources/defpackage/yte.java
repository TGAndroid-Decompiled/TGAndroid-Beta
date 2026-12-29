package defpackage;
public enum yte extends wue {
    public yte() {
        super("CharacterReferenceInRcdata", 3);
    }

    @Override
    public final void c(gse gseVar, yl1 yl1Var) {
        int[] c = gseVar.c(null, false);
        if (c == null) {
            gseVar.f('&');
        } else {
            gseVar.h(new String(c, 0, c.length));
        }
        gseVar.c = wue.c;
    }
}
