package defpackage;
public enum xqe extends vre {
    public xqe() {
        super("CharacterReferenceInRcdata", 3);
    }

    @Override
    public final void c(fpe fpeVar, xl1 xl1Var) {
        int[] c = fpeVar.c(null, false);
        if (c == null) {
            fpeVar.f('&');
        } else {
            fpeVar.h(new String(c, 0, c.length));
        }
        fpeVar.c = vre.c;
    }
}
