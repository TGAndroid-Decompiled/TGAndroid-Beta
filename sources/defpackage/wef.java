package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
public abstract class wef {
    public static boolean a(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, qxd qxdVar, Object obj, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(qxdVar, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(qxdVar) != obj && atomicReferenceFieldUpdater.get(qxdVar) != obj) {
                return false;
            }
        }
        return true;
    }
}
