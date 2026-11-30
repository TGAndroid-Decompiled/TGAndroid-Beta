package defpackage;

import sun.misc.Unsafe;
public abstract class ybf {
    public static boolean a(Unsafe unsafe, ijf ijfVar, long j, Object obj, Object obj2) {
        while (!unsafe.compareAndSwapObject(ijfVar, j, obj, obj2)) {
            if (unsafe.getObject(ijfVar, j) != obj && unsafe.getObject(ijfVar, j) != obj) {
                return false;
            }
        }
        return true;
    }
}
