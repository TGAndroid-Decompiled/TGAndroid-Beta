package defpackage;

import sun.misc.Unsafe;
public abstract class wff {
    public static boolean a(Unsafe unsafe, cnf cnfVar, long j, Object obj, Object obj2) {
        while (!unsafe.compareAndSwapObject(cnfVar, j, obj, obj2)) {
            if (unsafe.getObject(cnfVar, j) != obj && unsafe.getObject(cnfVar, j) != obj) {
                return false;
            }
        }
        return true;
    }
}
