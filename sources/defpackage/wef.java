package defpackage;

import sun.misc.Unsafe;
public abstract class wef {
    public static boolean a(Unsafe unsafe, cmf cmfVar, long j, Object obj, Object obj2) {
        while (!unsafe.compareAndSwapObject(cmfVar, j, obj, obj2)) {
            if (unsafe.getObject(cmfVar, j) != obj && unsafe.getObject(cmfVar, j) != obj) {
                return false;
            }
        }
        return true;
    }
}
