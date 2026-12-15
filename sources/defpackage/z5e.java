package defpackage;

import sun.misc.Unsafe;
public abstract class z5e {
    public static final jc1 a(qz2 qz2Var) {
        Unsafe unsafe;
        jc1 jc1Var;
        jc1 jc1Var2;
        if (!(qz2Var instanceof vr3)) {
            return new jc1(1, qz2Var);
        }
        vr3 vr3Var = (vr3) qz2Var;
        long j = vr3.n;
        loop0: while (true) {
            unsafe = cy.a;
            Object objectVolatile = unsafe.getObjectVolatile(vr3Var, j);
            jc1Var = null;
            vk9 vk9Var = ohc.b;
            if (objectVolatile == null) {
                unsafe.putObjectVolatile(vr3Var, j, vk9Var);
                jc1Var2 = null;
                break;
            } else if (objectVolatile instanceof jc1) {
                do {
                    unsafe = cy.a;
                    if (unsafe.compareAndSwapObject(vr3Var, vr3.n, objectVolatile, vk9Var)) {
                        jc1Var2 = (jc1) objectVolatile;
                        break loop0;
                    }
                } while (unsafe.getObjectVolatile(vr3Var, j) == objectVolatile);
            } else if (objectVolatile != vk9Var && !(objectVolatile instanceof Throwable)) {
                e95.j(objectVolatile, "Inconsistent state ");
                return null;
            }
        }
        if (jc1Var2 != null) {
            long j2 = jc1.n;
            Object objectVolatile2 = unsafe.getObjectVolatile(jc1Var2, j2);
            if ((objectVolatile2 instanceof hs2) && ((hs2) objectVolatile2).d != null) {
                jc1Var2.n();
            } else {
                unsafe.putIntVolatile(jc1Var2, jc1.f, 536870911);
                unsafe.putObjectVolatile(jc1Var2, j2, k9.a);
                jc1Var = jc1Var2;
            }
            if (jc1Var != null) {
                return jc1Var;
            }
        }
        return new jc1(2, qz2Var);
    }
}
