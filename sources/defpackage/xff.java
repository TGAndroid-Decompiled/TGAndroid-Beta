package defpackage;

import sun.misc.Unsafe;
public abstract class xff {
    public static boolean a(Unsafe unsafe, dnf dnfVar, long j, Object obj, Object obj2) {
        while (!unsafe.compareAndSwapObject(dnfVar, j, obj, obj2)) {
            if (unsafe.getObject(dnfVar, j) != obj && unsafe.getObject(dnfVar, j) != obj) {
                return false;
            }
        }
        return true;
    }
}
