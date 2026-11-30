package defpackage;
public final class zla extends jx2 {
    public ama a;
    public Object b;
    public final ama c;
    public int d;

    public zla(ama amaVar, jx2 jx2Var) {
        super(jx2Var);
        this.c = amaVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.a(null, this);
    }
}
