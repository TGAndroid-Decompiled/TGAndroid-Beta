package defpackage;
public final class x0a extends rz2 {
    public cia a;
    public mq7 b;
    public Object c;
    public final cia d;
    public int e;

    public x0a(cia ciaVar, rz2 rz2Var) {
        super(rz2Var);
        this.d = ciaVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.a0(this);
    }
}
