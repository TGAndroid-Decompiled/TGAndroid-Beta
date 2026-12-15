package defpackage;
public final class zi9 extends rz2 {
    public kq7 a;
    public Object b;
    public final aj9 c;
    public int d;

    public zi9(aj9 aj9Var, rz2 rz2Var) {
        super(rz2Var);
        this.c = aj9Var;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.a(this);
    }
}
