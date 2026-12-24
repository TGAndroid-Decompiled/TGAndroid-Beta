package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
public abstract class ywf {
    public static boolean a(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, mxf mxfVar, Object obj, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(mxfVar, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(mxfVar) != obj && atomicReferenceFieldUpdater.get(mxfVar) != obj) {
                return false;
            }
        }
        return true;
    }
}
