package defpackage;

import sun.misc.Unsafe;
public abstract class whf {
    public static boolean a(Unsafe unsafe, xof xofVar, long j, Object obj, Object obj2) {
        while (!unsafe.compareAndSwapObject(xofVar, j, obj, obj2)) {
            if (unsafe.getObject(xofVar, j) != obj && unsafe.getObject(xofVar, j) != obj) {
                return false;
            }
        }
        return true;
    }
}
