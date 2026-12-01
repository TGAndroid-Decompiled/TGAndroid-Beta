package defpackage;
public enum ysb {
    DEFAULT(etb.rg, etb.sg, etb.tg, etb.Gg, etb.Hg, etb.Ig),
    PRIMARY(etb.ug, etb.vg, etb.wg, etb.Jg, etb.Kg, etb.Lg),
    DANGER(etb.xg, etb.yg, etb.zg, etb.Mg, etb.Ng, etb.Og),
    SUCCESS(etb.Ag, etb.Bg, etb.Cg, etb.Pg, etb.Qg, etb.Rg),
    DEFAULT_IN_TEXT(etb.Dg, etb.Eg, etb.Fg, etb.Sg, etb.Tg, etb.Ug);
    
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;

    ysb(int i, int i2, int i3, int i4, int i5, int i6) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = i5;
        this.f = i6;
    }
}
