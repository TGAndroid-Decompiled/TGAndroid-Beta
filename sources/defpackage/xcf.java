package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
public abstract class xcf {
    public static boolean a(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, dff dffVar, Object obj, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(dffVar, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(dffVar) != obj && atomicReferenceFieldUpdater.get(dffVar) != obj) {
                return false;
            }
        }
        return true;
    }
}
