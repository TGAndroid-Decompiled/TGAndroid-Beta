package defpackage;
public final class y31 implements a7c {
    public final int a;
    public final kq4 b;
    public final wp3 c = new wp3();
    public kq4 d;
    public a7c e;
    public long f;

    public y31(int i, int i2, kq4 kq4Var) {
        this.a = i2;
        this.b = kq4Var;
    }

    @Override
    public final void a(long j, int i, int i2, int i3, z6c z6cVar) {
        long j2 = this.f;
        if (j2 != -9223372036854775807L && j >= j2) {
            this.e = this.c;
        }
        a7c a7cVar = this.e;
        String str = jhc.a;
        a7cVar.a(j, i, i2, i3, z6cVar);
    }

    @Override
    public final void b(m28 m28Var, int i, int i2) {
        a7c a7cVar = this.e;
        String str = jhc.a;
        a7cVar.e(i, m28Var);
    }

    @Override
    public final int c(f83 f83Var, int i, boolean z) {
        a7c a7cVar = this.e;
        String str = jhc.a;
        return a7cVar.f(f83Var, i, z);
    }

    @Override
    public final void e(int i, m28 m28Var) {
        nsb.b(this, m28Var, i);
    }

    @Override
    public final int f(f83 f83Var, int i, boolean z) {
        return c(f83Var, i, z);
    }

    @Override
    public final void g(kq4 kq4Var) {
        kq4 kq4Var2 = this.b;
        if (kq4Var2 != null) {
            kq4Var = kq4Var.d(kq4Var2);
        }
        this.d = kq4Var;
        a7c a7cVar = this.e;
        String str = jhc.a;
        a7cVar.g(kq4Var);
    }

    @Override
    public final void d(long j) {
    }
}
