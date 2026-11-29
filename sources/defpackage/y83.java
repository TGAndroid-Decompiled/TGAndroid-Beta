package defpackage;
public final class y83 extends gy2 {
    public Object a;
    public Object b;
    public Object c;
    public hb9 d;
    public w93 e;
    public Object f;
    public final z83 h;
    public int n;

    public y83(z83 z83Var, gy2 gy2Var) {
        super(gy2Var);
        this.h = z83Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.f = obj;
        this.n |= Integer.MIN_VALUE;
        return this.h.a(null, this);
    }
}
