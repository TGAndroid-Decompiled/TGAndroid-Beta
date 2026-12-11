package defpackage;
public final class w93 extends ez2 {
    public mga a;
    public Object b;
    public final mga c;
    public int d;

    public w93(mga mgaVar, ez2 ez2Var) {
        super(ez2Var);
        this.c = mgaVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.k(this);
    }
}
