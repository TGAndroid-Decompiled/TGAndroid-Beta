package defpackage;

import sun.misc.Unsafe;
public abstract class zif {
    public static lcf a;

    public static synchronized ohf a(vgf vgfVar) {
        ohf ohfVar;
        synchronized (zif.class) {
            lcf lcfVar = a;
            if (lcfVar == null) {
                lcfVar = new lcf((byte) 2);
                a = lcfVar;
            }
            ohfVar = (ohf) lcfVar.c(vgfVar);
        }
        return ohfVar;
    }

    public static boolean b(Unsafe unsafe, ipf ipfVar, long j, Object obj, Object obj2) {
        while (!unsafe.compareAndSwapObject(ipfVar, j, obj, obj2)) {
            if (unsafe.getObject(ipfVar, j) != obj && unsafe.getObject(ipfVar, j) != obj) {
                return false;
            }
        }
        return true;
    }

    public static synchronized ohf c() {
        ohf a2;
        synchronized (zif.class) {
            a2 = a(new Object());
        }
        return a2;
    }
}
