package defpackage;
public final class x93 extends ez2 {
    public Object a;
    public Object b;
    public Object c;
    public jg9 d;
    public va3 e;
    public Object f;
    public final y93 h;
    public int n;

    public x93(y93 y93Var, ez2 ez2Var) {
        super(ez2Var);
        this.h = y93Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.f = obj;
        this.n |= Integer.MIN_VALUE;
        return this.h.a(null, this);
    }
}
