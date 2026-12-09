package defpackage;

import sun.misc.Unsafe;
public abstract class z06 extends rj6 implements or3, uu5 {
    public j16 d;

    @Override
    public final ku7 b() {
        return null;
    }

    @Override
    public final void dispose() {
        z06 z06Var;
        Unsafe unsafe;
        long j;
        j16 j2 = j();
        while (true) {
            Object v = j2.v();
            if (v instanceof z06) {
                if (v == this) {
                    do {
                        unsafe = cy.a;
                        j = j16.b;
                        if (unsafe.compareAndSwapObject(j2, j, v, jod.g)) {
                            return;
                        }
                    } while (unsafe.getObjectVolatile(j2, j) == v);
                } else {
                    return;
                }
            } else if (!(v instanceof uu5) || ((uu5) v).b() == null) {
                return;
            } else {
                while (true) {
                    Object f = this.f();
                    if (!(f instanceof ii9)) {
                        if (f == this) {
                            rj6 rj6Var = (rj6) f;
                            return;
                        }
                        f.getClass();
                        rj6 rj6Var2 = (rj6) f;
                        Unsafe unsafe2 = cy.a;
                        long j3 = rj6.c;
                        ii9 ii9Var = (ii9) unsafe2.getObjectVolatile(rj6Var2, j3);
                        if (ii9Var == null) {
                            ii9Var = new ii9(rj6Var2);
                            unsafe2.putObjectVolatile(rj6Var2, j3, ii9Var);
                        }
                        ii9 ii9Var2 = ii9Var;
                        while (true) {
                            Unsafe unsafe3 = cy.a;
                            long j4 = rj6.a;
                            z06Var = this;
                            if (unsafe3.compareAndSwapObject(z06Var, j4, f, ii9Var2)) {
                                rj6Var2.d();
                                return;
                            } else if (unsafe3.getObjectVolatile(z06Var, j4) != f) {
                                break;
                            } else {
                                this = z06Var;
                            }
                        }
                    } else {
                        return;
                    }
                    this = z06Var;
                }
            }
        }
    }

    @Override
    public final boolean isActive() {
        return true;
    }

    public final j16 j() {
        j16 j16Var = this.d;
        if (j16Var != null) {
            return j16Var;
        }
        hx5.e("job");
        throw null;
    }

    public boolean k() {
        return false;
    }

    public void l(Throwable th) {
        throw null;
    }

    @Override
    public final String toString() {
        return getClass().getSimpleName() + '@' + ub3.a(this) + "[job@" + ub3.a(j()) + ']';
    }
}
