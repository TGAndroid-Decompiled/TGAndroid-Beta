package defpackage;
public final class w0c extends a1c {
    public int d;

    @Override
    public final int a(j1c j1cVar, c1c c1cVar, v0c v0cVar, int i, boolean z) {
        return Math.max(0, this.a - v0cVar.a(c1cVar, i));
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
