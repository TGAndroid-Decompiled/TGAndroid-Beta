package defpackage;
public final class w83 extends ey2 {
    public Object a;
    public Object b;
    public Object c;
    public fd9 d;
    public u93 e;
    public Object f;
    public final x83 h;
    public int n;

    public w83(x83 x83Var, ey2 ey2Var) {
        super(ey2Var);
        this.h = x83Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.f = obj;
        this.n |= Integer.MIN_VALUE;
        return this.h.a(null, this);
    }
}
