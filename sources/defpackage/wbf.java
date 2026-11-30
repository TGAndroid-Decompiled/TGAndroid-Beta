package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
public abstract class wbf {
    public static boolean a(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, ijf ijfVar, Object obj, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(ijfVar, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(ijfVar) != obj && atomicReferenceFieldUpdater.get(ijfVar) != obj) {
                return false;
            }
        }
        return true;
    }
}
