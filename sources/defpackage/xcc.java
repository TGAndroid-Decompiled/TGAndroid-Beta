package defpackage;
public final class xcc implements w46, v46 {
    public final ndc a;
    public final pa7 b;
    public final long c;
    public final int d;

    public xcc(ndc ndcVar, pa7 pa7Var, long j, int i) {
        this.a = ndcVar;
        this.b = pa7Var;
        this.c = j;
        this.d = i;
    }

    @Override
    public final void a(String str) {
        bm.f3(new tcc(this.a, str, this.b, this.c, this.d, (byte) 1));
    }

    @Override
    public final void l(Exception exc) {
        bm.f3(new sd7(this.a, this.b, this.c, this.d, (byte) 20));
    }
}
