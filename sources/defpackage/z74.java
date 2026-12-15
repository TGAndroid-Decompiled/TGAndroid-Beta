package defpackage;
public final class z74 extends b84 {
    public final jc1 c;
    public final d84 d;

    public z74(d84 d84Var, long j, jc1 jc1Var) {
        super(j);
        this.d = d84Var;
        this.c = jc1Var;
    }

    @Override
    public final void run() {
        this.c.C(this.d);
    }

    @Override
    public final String toString() {
        return super.toString() + this.c;
    }
}
