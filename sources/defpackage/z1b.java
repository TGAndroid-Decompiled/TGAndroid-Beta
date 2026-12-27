package defpackage;
public final class z1b extends q13 {
    public a2b a;
    public Object b;
    public final a2b c;
    public int d;

    public z1b(a2b a2bVar, q13 q13Var) {
        super(q13Var);
        this.c = a2bVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.a(null, this);
    }
}
