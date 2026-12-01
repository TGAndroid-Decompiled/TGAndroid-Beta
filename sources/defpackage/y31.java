package defpackage;
public final class y31 implements x6c {
    public final int a;
    public final jq4 b;
    public final vp3 c = new vp3();
    public jq4 d;
    public x6c e;
    public long f;

    public y31(int i, int i2, jq4 jq4Var) {
        this.a = i2;
        this.b = jq4Var;
    }

    @Override
    public final void a(long j, int i, int i2, int i3, w6c w6cVar) {
        long j2 = this.f;
        if (j2 != -9223372036854775807L && j >= j2) {
            this.e = this.c;
        }
        x6c x6cVar = this.e;
        String str = ghc.a;
        x6cVar.a(j, i, i2, i3, w6cVar);
    }

    @Override
    public final void b(j28 j28Var, int i, int i2) {
        x6c x6cVar = this.e;
        String str = ghc.a;
        x6cVar.e(i, j28Var);
    }

    @Override
    public final int c(f83 f83Var, int i, boolean z) {
        x6c x6cVar = this.e;
        String str = ghc.a;
        return x6cVar.f(f83Var, i, z);
    }

    @Override
    public final void e(int i, j28 j28Var) {
        ksb.b(this, j28Var, i);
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
        x6c x6cVar = this.e;
        String str = ghc.a;
        x6cVar.g(jq4Var);
    }

    @Override
    public final void d(long j) {
    }
}
