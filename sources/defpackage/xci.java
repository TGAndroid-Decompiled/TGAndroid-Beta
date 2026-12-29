package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
public abstract class xci {
    public static boolean a(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, phi phiVar, Object obj, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(phiVar, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(phiVar) != obj && atomicReferenceFieldUpdater.get(phiVar) != obj) {
                return false;
            }
        }
        return true;
    }
}
