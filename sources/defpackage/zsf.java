package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
public abstract class zsf {
    public static boolean a(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, jbe jbeVar, Object obj, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(jbeVar, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(jbeVar) != obj && atomicReferenceFieldUpdater.get(jbeVar) != obj) {
                return false;
            }
        }
        return true;
    }
}
