package defpackage;
public final class xbc implements l36, k36 {
    public final ncc a;
    public final e97 b;
    public final long c;
    public final int d;

    public xbc(ncc nccVar, e97 e97Var, long j, int i) {
        this.a = nccVar;
        this.b = e97Var;
        this.c = j;
        this.d = i;
    }

    @Override
    public final void a(String str) {
        pl.e3(new tbc(this.a, str, this.b, this.c, this.d, (byte) 1));
    }

    @Override
    public final void l(Exception exc) {
        pl.e3(new fc7(this.a, this.b, this.c, this.d, (byte) 20));
    }
}
