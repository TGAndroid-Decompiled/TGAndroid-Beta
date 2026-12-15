package defpackage;
public final class xsa extends rz2 {
    public ysa a;
    public Object b;
    public final ysa c;
    public int d;

    public xsa(ysa ysaVar, rz2 rz2Var) {
        super(rz2Var);
        this.c = ysaVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.a(null, this);
    }
}
