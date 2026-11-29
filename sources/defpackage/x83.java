package defpackage;
public final class x83 extends gy2 {
    public nba a;
    public Object b;
    public final nba c;
    public int d;

    public x83(nba nbaVar, gy2 gy2Var) {
        super(gy2Var);
        this.c = nbaVar;
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.k(this);
    }
}
