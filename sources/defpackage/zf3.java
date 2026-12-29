package defpackage;
public final class zf3 extends fg3 implements Comparable {
    public final int e;
    public final int f;

    public zf3(int i, a0f a0fVar, int i2, cg3 cg3Var, int i3) {
        super(i, a0fVar, i2);
        this.e = y69.c(i3, cg3Var.B0) ? 1 : 0;
        this.f = this.d.b();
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
