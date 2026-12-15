package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
public abstract class yif {
    public static boolean a(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, okf okfVar, Object obj, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(okfVar, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(okfVar) != obj && atomicReferenceFieldUpdater.get(okfVar) != obj) {
                return false;
            }
        }
        return true;
    }
}
