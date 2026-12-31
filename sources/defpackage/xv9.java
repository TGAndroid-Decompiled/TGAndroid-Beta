package defpackage;
public final class xv9 extends ix2 {
    public r7g a;
    public on7 b;
    public Object c;
    public final r7g d;
    public int e;

    public xv9(r7g r7gVar, ix2 ix2Var) {
        super(ix2Var);
        this.d = r7gVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return this.d.Q(this);
    }
}
