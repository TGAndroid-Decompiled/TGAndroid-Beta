package defpackage;
public final class xf4 extends yy2 {
    public yf4 a;
    public Object b;
    public Object c;
    public jg4 d;
    public Object e;
    public final yf4 f;
    public int h;

    public xf4(yf4 yf4Var, yy2 yy2Var) {
        super(yy2Var);
        this.f = yf4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.e = obj;
        this.h |= Integer.MIN_VALUE;
        return this.f.b(null, this);
    }
}
