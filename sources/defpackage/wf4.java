package defpackage;
public final class wf4 extends xy2 {
    public xf4 a;
    public Object b;
    public Object c;
    public ig4 d;
    public Object e;
    public final xf4 f;
    public int h;

    public wf4(xf4 xf4Var, xy2 xy2Var) {
        super(xy2Var);
        this.f = xf4Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.e = obj;
        this.h |= Integer.MIN_VALUE;
        return this.f.b(null, this);
    }
}
