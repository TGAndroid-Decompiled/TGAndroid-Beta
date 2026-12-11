package defpackage;

import sun.misc.Unsafe;
public abstract class xef {
    public static boolean a(Unsafe unsafe, qxd qxdVar, long j, Object obj, Object obj2) {
        while (!unsafe.compareAndSwapObject(qxdVar, j, obj, obj2)) {
            if (unsafe.getObject(qxdVar, j) != obj && unsafe.getObject(qxdVar, j) != obj) {
                return false;
            }
        }
        return true;
    }
}
