package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
public abstract class zgf {
    public static boolean a(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, szd szdVar, Object obj, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(szdVar, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(szdVar) != obj && atomicReferenceFieldUpdater.get(szdVar) != obj) {
                return false;
            }
        }
        return true;
    }
}
