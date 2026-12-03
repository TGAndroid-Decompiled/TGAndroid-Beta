package defpackage;
public final class wf4 extends yy2 {
    public yf4 a;
    public ff4 b;
    public boolean c;
    public Object d;
    public final yf4 e;
    public int f;

    public wf4(yf4 yf4Var, yy2 yy2Var) {
        super(yy2Var);
        this.e = yf4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= Integer.MIN_VALUE;
        return this.e.a(null, this);
    }
}
