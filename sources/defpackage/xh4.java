package defpackage;
public final class xh4 extends xy2 {
    public zh4 a;
    public fh4 b;
    public boolean c;
    public Object d;
    public final zh4 e;
    public int f;

    public xh4(zh4 zh4Var, xy2 xy2Var) {
        super(xy2Var);
        this.e = zh4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= Integer.MIN_VALUE;
        return this.e.a(null, this);
    }
}
