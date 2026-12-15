package defpackage;
public enum yxb {
    DEFAULT(eyb.jg, eyb.kg, eyb.lg, eyb.yg, eyb.zg, eyb.Ag),
    PRIMARY(eyb.mg, eyb.ng, eyb.og, eyb.Bg, eyb.Cg, eyb.Dg),
    DANGER(eyb.pg, eyb.qg, eyb.rg, eyb.Eg, eyb.Fg, eyb.Gg),
    SUCCESS(eyb.sg, eyb.tg, eyb.ug, eyb.Hg, eyb.Ig, eyb.Jg),
    DEFAULT_IN_TEXT(eyb.vg, eyb.wg, eyb.xg, eyb.Kg, eyb.Lg, eyb.Mg);
    
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;

    yxb(int i, int i2, int i3, int i4, int i5, int i6) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = i5;
        this.f = i6;
    }
}
