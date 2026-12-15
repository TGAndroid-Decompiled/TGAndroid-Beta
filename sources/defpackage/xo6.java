package defpackage;

import java.util.HashMap;
public final class xo6 extends ied {
    public final HashMap l;
    public final HashMap m;

    public xo6(bi0 bi0Var) {
        super(new es6(bi0Var, false));
        this.l = new HashMap();
        this.m = new HashMap();
    }

    @Override
    public final c07 c(z57 z57Var, v37 v37Var, long j) {
        return this.k.c(z57Var, v37Var, j);
    }

    @Override
    public final h2c h() {
        return new wo6(((es6) this.k).o, (byte) 0);
    }

    @Override
    public final boolean j() {
        return false;
    }

    @Override
    public final void o(c07 c07Var) {
        this.k.o(c07Var);
        z57 z57Var = (z57) this.m.remove(c07Var);
        if (z57Var != null) {
            this.l.remove(z57Var);
        }
    }

    @Override
    public final z57 z(z57 z57Var) {
        return z57Var;
    }
}
