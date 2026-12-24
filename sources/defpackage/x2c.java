package defpackage;
public final class x2c extends b3c {
    public int d;

    @Override
    public final int a(k3c k3cVar, d3c d3cVar, w2c w2cVar, int i, boolean z) {
        return Math.max(0, this.a - w2cVar.a(d3cVar, i));
    }

    @Override
    public final void b(int i, int i2) {
        super.b(i, i2);
        this.d = Math.max(this.d, i + i2);
    }

    @Override
    public final void c() {
        super.c();
        this.d = Integer.MIN_VALUE;
    }

    @Override
    public final int d(boolean z) {
        return Math.max(super.d(z), this.d);
    }
}
