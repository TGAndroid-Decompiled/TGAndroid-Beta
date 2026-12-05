package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
public abstract class zff {
    public static boolean a(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, vhf vhfVar, Object obj, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(vhfVar, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(vhfVar) != obj && atomicReferenceFieldUpdater.get(vhfVar) != obj) {
                return false;
            }
        }
        return true;
    }
}
