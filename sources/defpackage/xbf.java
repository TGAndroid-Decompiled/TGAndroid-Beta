package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
public abstract class xbf {
    public static boolean a(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, eef eefVar, Object obj, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(eefVar, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(eefVar) != obj && atomicReferenceFieldUpdater.get(eefVar) != obj) {
                return false;
            }
        }
        return true;
    }
}
