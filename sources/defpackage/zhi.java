package defpackage;

import sun.misc.Unsafe;
public abstract class zhi {
    public static boolean a(Unsafe unsafe, oxg oxgVar, long j, Object obj, Object obj2) {
        while (!unsafe.compareAndSwapObject(oxgVar, j, obj, obj2)) {
            if (unsafe.getObject(oxgVar, j) != obj && unsafe.getObject(oxgVar, j) != obj) {
                return false;
            }
        }
        return true;
    }
}
