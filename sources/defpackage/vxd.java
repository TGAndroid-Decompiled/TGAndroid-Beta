package defpackage;

import sun.misc.Unsafe;
public abstract class vxd {
    public static final xa1 a(ix2 ix2Var) {
        Unsafe unsafe;
        xa1 xa1Var;
        xa1 xa1Var2;
        if (!(ix2Var instanceof ip3)) {
            return new xa1(1, ix2Var);
        }
        ip3 ip3Var = (ip3) ix2Var;
        long j = ip3.n;
        loop0: while (true) {
            unsafe = ex.a;
            Object objectVolatile = unsafe.getObjectVolatile(ip3Var, j);
            xa1Var = null;
            px5 px5Var = iac.b;
            if (objectVolatile == null) {
                unsafe.putObjectVolatile(ip3Var, j, px5Var);
                xa1Var2 = null;
                break;
            } else if (objectVolatile instanceof xa1) {
                do {
                    unsafe = ex.a;
                    if (unsafe.compareAndSwapObject(ip3Var, ip3.n, objectVolatile, px5Var)) {
                        xa1Var2 = (xa1) objectVolatile;
                        break loop0;
                    }
                } while (unsafe.getObjectVolatile(ip3Var, j) == objectVolatile);
            } else if (objectVolatile != px5Var && !(objectVolatile instanceof Throwable)) {
                kr5.h(objectVolatile, "Inconsistent state ");
                return null;
            }
        }
        if (xa1Var2 != null) {
            long j2 = xa1.n;
            Object objectVolatile2 = unsafe.getObjectVolatile(xa1Var2, j2);
            if ((objectVolatile2 instanceof fq2) && ((fq2) objectVolatile2).d != null) {
                xa1Var2.n();
            } else {
                unsafe.putIntVolatile(xa1Var2, xa1.f, 536870911);
                unsafe.putObjectVolatile(xa1Var2, j2, h9.a);
                xa1Var = xa1Var2;
            }
            if (xa1Var != null) {
                return xa1Var;
            }
        }
        return new xa1(2, ix2Var);
    }
}
