package defpackage;

import sun.misc.Unsafe;
public abstract class w16 extends pk6 implements es3, rv5 {
    public g26 d;

    @Override
    public final yu7 b() {
        return null;
    }

    @Override
    public final void dispose() {
        w16 w16Var;
        Unsafe unsafe;
        long j;
        g26 j2 = j();
        while (true) {
            Object v = j2.v();
            if (v instanceof w16) {
                if (v == this) {
                    do {
                        unsafe = cy.a;
                        j = g26.b;
                        if (unsafe.compareAndSwapObject(j2, j, v, gqd.g)) {
                            return;
                        }
                    } while (unsafe.getObjectVolatile(j2, j) == v);
                } else {
                    return;
                }
            } else if (!(v instanceof rv5) || ((rv5) v).b() == null) {
                return;
            } else {
                while (true) {
                    Object f = this.f();
                    if (!(f instanceof fj9)) {
                        if (f == this) {
                            pk6 pk6Var = (pk6) f;
                            return;
                        }
                        f.getClass();
                        pk6 pk6Var2 = (pk6) f;
                        Unsafe unsafe2 = cy.a;
                        long j3 = pk6.c;
                        fj9 fj9Var = (fj9) unsafe2.getObjectVolatile(pk6Var2, j3);
                        if (fj9Var == null) {
                            fj9Var = new fj9(pk6Var2);
                            unsafe2.putObjectVolatile(pk6Var2, j3, fj9Var);
                        }
                        fj9 fj9Var2 = fj9Var;
                        while (true) {
                            Unsafe unsafe3 = cy.a;
                            long j4 = pk6.a;
                            w16Var = this;
                            if (unsafe3.compareAndSwapObject(w16Var, j4, f, fj9Var2)) {
                                pk6Var2.d();
                                return;
                            } else if (unsafe3.getObjectVolatile(w16Var, j4) != f) {
                                break;
                            } else {
                                this = w16Var;
                            }
                        }
                    } else {
                        return;
                    }
                    this = w16Var;
                }
            }
        }
    }

    @Override
    public final boolean isActive() {
        return true;
    }

    public final g26 j() {
        g26 g26Var = this.d;
        if (g26Var != null) {
            return g26Var;
        }
        ey5.e("job");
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
