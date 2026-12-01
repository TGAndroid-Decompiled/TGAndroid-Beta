package defpackage;
public enum wsb {
    DEFAULT(ctb.rg, ctb.sg, ctb.tg, ctb.Gg, ctb.Hg, ctb.Ig),
    PRIMARY(ctb.ug, ctb.vg, ctb.wg, ctb.Jg, ctb.Kg, ctb.Lg),
    DANGER(ctb.xg, ctb.yg, ctb.zg, ctb.Mg, ctb.Ng, ctb.Og),
    SUCCESS(ctb.Ag, ctb.Bg, ctb.Cg, ctb.Pg, ctb.Qg, ctb.Rg),
    DEFAULT_IN_TEXT(ctb.Dg, ctb.Eg, ctb.Fg, ctb.Sg, ctb.Tg, ctb.Ug);
    
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;

    wsb(int i, int i2, int i3, int i4, int i5, int i6) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = i5;
        this.f = i6;
    }
}
