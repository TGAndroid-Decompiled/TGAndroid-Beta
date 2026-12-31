package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
public abstract class whi {
    public static boolean a(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, oxg oxgVar, Object obj, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(oxgVar, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(oxgVar) != obj && atomicReferenceFieldUpdater.get(oxgVar) != obj) {
                return false;
            }
        }
        return true;
    }
}
