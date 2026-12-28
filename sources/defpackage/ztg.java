package defpackage;

import sun.misc.Unsafe;
public abstract class ztg {
    public static final lc1 a(uy2 uy2Var) {
        Unsafe unsafe;
        lc1 lc1Var;
        lc1 lc1Var2;
        if (!(uy2Var instanceof ns3)) {
            return new lc1(1, uy2Var);
        }
        ns3 ns3Var = (ns3) uy2Var;
        long j = ns3.n;
        loop0: while (true) {
            unsafe = ny.a;
            Object objectVolatile = unsafe.getObjectVolatile(ns3Var, j);
            lc1Var = null;
            lv2 lv2Var = l1g.b;
            if (objectVolatile == null) {
                unsafe.putObjectVolatile(ns3Var, j, lv2Var);
                lc1Var2 = null;
                break;
            } else if (objectVolatile instanceof lc1) {
                do {
                    unsafe = ny.a;
                    if (unsafe.compareAndSwapObject(ns3Var, ns3.n, objectVolatile, lv2Var)) {
                        lc1Var2 = (lc1) objectVolatile;
                        break loop0;
                    }
                } while (unsafe.getObjectVolatile(ns3Var, j) == objectVolatile);
            } else if (objectVolatile != lv2Var && !(objectVolatile instanceof Throwable)) {
                ua5.j(objectVolatile, "Inconsistent state ");
                return null;
            }
        }
        if (lc1Var2 != null) {
            long j2 = lc1.n;
            Object objectVolatile2 = unsafe.getObjectVolatile(lc1Var2, j2);
            if ((objectVolatile2 instanceof sr2) && ((sr2) objectVolatile2).d != null) {
                lc1Var2.n();
            } else {
                unsafe.putIntVolatile(lc1Var2, lc1.f, 536870911);
                unsafe.putObjectVolatile(lc1Var2, j2, i9.a);
                lc1Var = lc1Var2;
            }
            if (lc1Var != null) {
                return lc1Var;
            }
        }
        return new lc1(2, uy2Var);
    }
}
