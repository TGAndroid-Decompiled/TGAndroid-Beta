package defpackage;
public final class zia extends rz2 {
    public Object a;
    public final aja b;
    public int c;

    public zia(aja ajaVar, rz2 rz2Var) {
        super(rz2Var);
        this.b = ajaVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.a = obj;
        this.c |= Integer.MIN_VALUE;
        return this.b.a(this);
    }
}
