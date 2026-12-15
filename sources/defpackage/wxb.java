package defpackage;
public enum wxb {
    DEFAULT(cyb.jg, cyb.kg, cyb.lg, cyb.yg, cyb.zg, cyb.Ag),
    PRIMARY(cyb.mg, cyb.ng, cyb.og, cyb.Bg, cyb.Cg, cyb.Dg),
    DANGER(cyb.pg, cyb.qg, cyb.rg, cyb.Eg, cyb.Fg, cyb.Gg),
    SUCCESS(cyb.sg, cyb.tg, cyb.ug, cyb.Hg, cyb.Ig, cyb.Jg),
    DEFAULT_IN_TEXT(cyb.vg, cyb.wg, cyb.xg, cyb.Kg, cyb.Lg, cyb.Mg);
    
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;

    wxb(int i, int i2, int i3, int i4, int i5, int i6) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = i5;
        this.f = i6;
    }
}
