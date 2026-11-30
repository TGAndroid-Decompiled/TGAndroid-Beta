package defpackage;
public final class z73 extends jx2 {
    public Object a;
    public Object b;
    public Object c;
    public xa9 d;
    public x83 e;
    public Object f;
    public final a83 h;
    public int n;

    public z73(a83 a83Var, jx2 jx2Var) {
        super(jx2Var);
        this.h = a83Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.f = obj;
        this.n |= Integer.MIN_VALUE;
        return this.h.a(null, this);
    }
}
