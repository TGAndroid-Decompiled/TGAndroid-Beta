package defpackage;

import sun.misc.Unsafe;
public abstract class y16 extends rk6 implements es3, tv5 {
    public i26 d;

    @Override
    public final av7 b() {
        return null;
    }

    @Override
    public final void dispose() {
        y16 y16Var;
        Unsafe unsafe;
        long j;
        i26 j2 = j();
        while (true) {
            Object v = j2.v();
            if (v instanceof y16) {
                if (v == this) {
                    do {
                        unsafe = cy.a;
                        j = i26.b;
                        if (unsafe.compareAndSwapObject(j2, j, v, iqd.g)) {
                            return;
                        }
                    } while (unsafe.getObjectVolatile(j2, j) == v);
                } else {
                    return;
                }
            } else if (!(v instanceof tv5) || ((tv5) v).b() == null) {
                return;
            } else {
                while (true) {
                    Object f = this.f();
                    if (!(f instanceof hj9)) {
                        if (f == this) {
                            rk6 rk6Var = (rk6) f;
                            return;
                        }
                        f.getClass();
                        rk6 rk6Var2 = (rk6) f;
                        Unsafe unsafe2 = cy.a;
                        long j3 = rk6.c;
                        hj9 hj9Var = (hj9) unsafe2.getObjectVolatile(rk6Var2, j3);
                        if (hj9Var == null) {
                            hj9Var = new hj9(rk6Var2);
                            unsafe2.putObjectVolatile(rk6Var2, j3, hj9Var);
                        }
                        hj9 hj9Var2 = hj9Var;
                        while (true) {
                            Unsafe unsafe3 = cy.a;
                            long j4 = rk6.a;
                            y16Var = this;
                            if (unsafe3.compareAndSwapObject(y16Var, j4, f, hj9Var2)) {
                                rk6Var2.d();
                                return;
                            } else if (unsafe3.getObjectVolatile(y16Var, j4) != f) {
                                break;
                            } else {
                                this = y16Var;
                            }
                        }
                    } else {
                        return;
                    }
                    this = y16Var;
                }
            }
        }
    }

    @Override
    public final boolean isActive() {
        return true;
    }

    public final i26 j() {
        i26 i26Var = this.d;
        if (i26Var != null) {
            return i26Var;
        }
        gy5.e("job");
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
        return getClass().getSimpleName() + '@' + gc3.a(this) + "[job@" + gc3.a(j()) + ']';
    }
}
