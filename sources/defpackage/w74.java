package defpackage;
public final class w74 extends y74 {
    public final jc1 c;
    public final a84 d;

    public w74(a84 a84Var, long j, jc1 jc1Var) {
        super(j);
        this.d = a84Var;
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
