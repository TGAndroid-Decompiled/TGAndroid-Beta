package defpackage;
public final class y31 implements c7c {
    public final int a;
    public final jq4 b;
    public final vp3 c = new vp3();
    public jq4 d;
    public c7c e;
    public long f;

    public y31(int i, int i2, jq4 jq4Var) {
        this.a = i2;
        this.b = jq4Var;
    }

    @Override
    public final void a(long j, int i, int i2, int i3, b7c b7cVar) {
        long j2 = this.f;
        if (j2 != -9223372036854775807L && j >= j2) {
            this.e = this.c;
        }
        c7c c7cVar = this.e;
        String str = mhc.a;
        c7cVar.a(j, i, i2, i3, b7cVar);
    }

    @Override
    public final void b(n28 n28Var, int i, int i2) {
        c7c c7cVar = this.e;
        String str = mhc.a;
        c7cVar.e(i, n28Var);
    }

    @Override
    public final int c(f83 f83Var, int i, boolean z) {
        c7c c7cVar = this.e;
        String str = mhc.a;
        return c7cVar.f(f83Var, i, z);
    }

    @Override
    public final void e(int i, n28 n28Var) {
        psb.b(this, n28Var, i);
    }

    @Override
    public final int f(f83 f83Var, int i, boolean z) {
        return c(f83Var, i, z);
    }

    @Override
    public final void g(jq4 jq4Var) {
        jq4 jq4Var2 = this.b;
        if (jq4Var2 != null) {
            jq4Var = jq4Var.d(jq4Var2);
        }
        this.d = jq4Var;
        c7c c7cVar = this.e;
        String str = mhc.a;
        c7cVar.g(jq4Var);
    }

    @Override
    public final void d(long j) {
    }
}
