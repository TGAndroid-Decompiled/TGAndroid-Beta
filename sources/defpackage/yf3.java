package defpackage;
public final class yf3 extends eg3 implements Comparable {
    public final int e;
    public final int f;

    public yf3(int i, wwe wweVar, int i2, bg3 bg3Var, int i3) {
        super(i, wweVar, i2);
        this.e = g59.c(i3, bg3Var.B0) ? 1 : 0;
        this.f = this.d.b();
    }

    @Override
    public final int a() {
        return this.e;
    }

    @Override
    public final int compareTo(Object obj) {
        return Integer.compare(this.f, ((yf3) obj).f);
    }
}
