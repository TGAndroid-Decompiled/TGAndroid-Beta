package defpackage;
public final class yo7 extends hz2 {
    public Object a;
    public Object b;
    public Object c;
    public Object d;
    public final ap7 e;
    public int f;

    public yo7(ap7 ap7Var, gz2 gz2Var) {
        super(gz2Var);
        this.e = ap7Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= Integer.MIN_VALUE;
        return this.e.c(null, this);
    }
}
