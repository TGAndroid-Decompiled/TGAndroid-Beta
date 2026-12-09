package defpackage;
public final class z93 extends hz2 {
    public Object a;
    public Object b;
    public Object c;
    public sg9 d;
    public xa3 e;
    public Object f;
    public final aa3 h;
    public int n;

    public z93(aa3 aa3Var, hz2 hz2Var) {
        super(hz2Var);
        this.h = aa3Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.f = obj;
        this.n |= Integer.MIN_VALUE;
        return this.h.a(null, this);
    }
}
