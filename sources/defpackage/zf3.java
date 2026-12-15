package defpackage;
public final class zf3 extends fg3 implements Comparable {
    public final int e;
    public final int f;

    public zf3(int i, zbc zbcVar, int i2, cg3 cg3Var, int i3) {
        super(i, zbcVar, i2);
        int i4;
        this.e = d37.c(i3, cg3Var.B0) ? 1 : 0;
        hs4 hs4Var = this.d;
        int i5 = hs4Var.A;
        int i6 = -1;
        if (i5 != -1 && (i4 = hs4Var.B) != -1) {
            i6 = i5 * i4;
        }
        this.f = i6;
    }

    @Override
    public final int a() {
        return this.e;
    }

    @Override
    public final int compareTo(Object obj) {
        return Integer.compare(this.f, ((zf3) obj).f);
    }
}
