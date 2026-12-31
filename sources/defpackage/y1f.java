package defpackage;
public enum y1f extends s3f {
    public y1f() {
        super("CharacterReferenceInData", 1);
    }

    @Override
    public final void c(c1f c1fVar, fl1 fl1Var) {
        int[] c = c1fVar.c(null, false);
        if (c == null) {
            c1fVar.f('&');
        } else {
            c1fVar.h(new String(c, 0, c.length));
        }
        c1fVar.c = s3f.a;
    }
}
