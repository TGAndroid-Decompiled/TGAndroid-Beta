package defpackage;
public enum z0c extends x1c {
    public z0c() {
        super("CharacterReferenceInRcdata", 3);
    }

    @Override
    public final void c(hzb hzbVar, wk1 wk1Var) {
        int[] c = hzbVar.c(null, false);
        if (c == null) {
            hzbVar.f('&');
        } else {
            hzbVar.h(new String(c, 0, c.length));
        }
        hzbVar.c = x1c.c;
    }
}
