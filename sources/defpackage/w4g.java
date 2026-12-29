package defpackage;
public abstract class w4g extends et2 {
    public final ri0 k;

    public w4g(ri0 ri0Var) {
        this.k = ri0Var;
    }

    public void A(dqe dqeVar) {
        n(new vp6(dqeVar, (byte) 0));
    }

    public void B() {
        y(null, this.k);
    }

    @Override
    public boolean a(u07 u07Var) {
        return this.k.a(u07Var);
    }

    @Override
    public dqe h() {
        return this.k.h();
    }

    @Override
    public final u07 i() {
        return this.k.i();
    }

    @Override
    public boolean j() {
        return this.k.j();
    }

    @Override
    public final void m(b1f b1fVar) {
        this.j = lbf.r(null);
        B();
    }

    @Override
    public void t(u07 u07Var) {
        this.k.t(u07Var);
    }

    @Override
    public final h77 u(Integer num, h77 h77Var) {
        Void r1 = (Void) num;
        return z(h77Var);
    }

    @Override
    public final long v(long j, Integer num) {
        Void r3 = (Void) num;
        return j;
    }

    @Override
    public final int w(int i, Integer num) {
        Void r2 = (Void) num;
        return i;
    }

    @Override
    public final void x(Integer num, ri0 ri0Var, dqe dqeVar) {
        Void r1 = (Void) num;
        A(dqeVar);
    }

    public h77 z(h77 h77Var) {
        return h77Var;
    }
}
