package defpackage;
public enum w0c extends q2c {
    public w0c() {
        super("CharacterReferenceInData", 1);
    }

    @Override
    public final void c(a0c a0cVar, kl1 kl1Var) {
        int[] c = a0cVar.c(null, false);
        if (c == null) {
            a0cVar.f('&');
        } else {
            a0cVar.h(new String(c, 0, c.length));
        }
        a0cVar.c = q2c.a;
    }
}
