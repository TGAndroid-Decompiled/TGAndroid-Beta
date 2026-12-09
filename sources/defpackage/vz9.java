package defpackage;
public final class vz9 extends hz2 {
    public uga a;
    public xp7 b;
    public Object c;
    public final uga d;
    public int e;

    public vz9(uga ugaVar, hz2 hz2Var) {
        super(hz2Var);
        this.d = ugaVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.Z(this);
    }
}
