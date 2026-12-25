package defpackage;
public final class yid {
    public final int a;
    public final long b;

    public yid(int i, long j) {
        this.a = i;
        this.b = j;
    }

    public static yid a(vg3 vg3Var, yd8 yd8Var) {
        vg3Var.h(yd8Var.a, 0, 8, false);
        yd8Var.N(0);
        return new yid(yd8Var.m(), yd8Var.r());
    }
}
