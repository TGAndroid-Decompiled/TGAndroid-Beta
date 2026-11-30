package defpackage;
public final class yoa extends pg0 {
    public final int F;
    public final ip4 G;
    public long H;
    public boolean I;

    public yoa(q73 q73Var, w73 w73Var, ip4 ip4Var, int i, Object obj, long j, long j2, long j3, int i2, ip4 ip4Var2) {
        super(q73Var, w73Var, ip4Var, i, obj, j, j2, -9223372036854775807L, -9223372036854775807L, j3);
        this.F = i2;
        this.G = ip4Var2;
    }

    @Override
    public final void a() {
        hv9[] hv9VarArr;
        p4b p4bVar = this.r;
        th2 th2Var = this.y;
        th2Var.getClass();
        int i = 0;
        for (hv9 hv9Var : (hv9[]) th2Var.c) {
            if (hv9Var.I != 0) {
                hv9Var.I = 0L;
                hv9Var.C = true;
            }
        }
        o4c V = th2Var.V(this.F);
        V.g(this.G);
        try {
            long open = p4bVar.open(this.b.b(this.H));
            if (open != -1) {
                open += this.H;
            }
            lb3 lb3Var = new lb3(p4bVar, this.H, open);
            while (true) {
                long j = this.H;
                if (i != -1) {
                    this.H = j + i;
                    i = V.f(lb3Var, Integer.MAX_VALUE, true);
                } else {
                    V.a(this.h, 1, (int) j, 0, null);
                    ije.a(p4bVar);
                    this.I = true;
                    return;
                }
            }
        } catch (Throwable th) {
            ije.a(p4bVar);
            throw th;
        }
    }

    @Override
    public final boolean d() {
        return this.I;
    }

    @Override
    public final void c() {
    }
}
