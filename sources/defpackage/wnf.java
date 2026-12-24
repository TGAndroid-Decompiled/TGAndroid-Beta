package defpackage;

import sun.misc.Unsafe;
public abstract class wnf {
    public static boolean a(Unsafe unsafe, xuf xufVar, long j, Object obj, Object obj2) {
        while (!unsafe.compareAndSwapObject(xufVar, j, obj, obj2)) {
            if (unsafe.getObject(xufVar, j) != obj && unsafe.getObject(xufVar, j) != obj) {
                return false;
            }
        }
        return true;
    }
}
