package defpackage;
public final class xh3 extends di3 implements Comparable {
    public final int e;
    public final int f;

    public xh3(int i, nkc nkcVar, int i2, ai3 ai3Var, int i3) {
        super(i, nkcVar, i2);
        this.e = le9.d(i3, ai3Var.B0) ? 1 : 0;
        this.f = this.d.b();
    }

    @Override
    public final int a() {
        return this.e;
    }

    @Override
    public final int compareTo(Object obj) {
        return Integer.compare(this.f, ((xh3) obj).f);
    }
}
