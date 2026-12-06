package defpackage;
public final class ybc implements q36, p36 {
    public final tcc a;
    public final k97 b;
    public final z21 c;
    public final uq2 d;

    public ybc(tcc tccVar, k97 k97Var, z21 z21Var, uq2 uq2Var) {
        this.a = tccVar;
        this.b = k97Var;
        this.c = z21Var;
        this.d = uq2Var;
    }

    @Override
    public final void a(String str) {
        ul.e3(new h4b(this.a, this.b, str, this.c, this.d, (byte) 9));
    }

    @Override
    public final void n(Exception exc) {
        ul.e3(new zza(this.a, this.b, this.c, this.d, (byte) 17));
    }
}
