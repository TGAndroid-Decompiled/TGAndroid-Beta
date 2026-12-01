package defpackage;

import sun.misc.Unsafe;
public abstract class xef {
    public static boolean a(Unsafe unsafe, dmf dmfVar, long j, Object obj, Object obj2) {
        while (!unsafe.compareAndSwapObject(dmfVar, j, obj, obj2)) {
            if (unsafe.getObject(dmfVar, j) != obj && unsafe.getObject(dmfVar, j) != obj) {
                return false;
            }
        }
        return true;
    }
}
